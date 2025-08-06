class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int start = 0;
        int end = mountainArr.length() - 1;

        // Find peak index
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (mountainArr.get(mid) > mountainArr.get(mid + 1)) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }

        int peak = start;

        // Binary search in ascending part
        int result = ascending(mountainArr, target, 0, peak);
        if (result != -1) {
            return result;
        }

        // Binary search in descending part
        return descending(mountainArr, target, peak + 1, mountainArr.length() - 1);
    }

    static int ascending(MountainArray arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int midVal = arr.get(mid);

            if (midVal > target) {
                end = mid - 1;
            } else if (midVal < target) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    static int descending(MountainArray arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int midVal = arr.get(mid);

            if (midVal == target) {
                return mid;
            }
            if (midVal > target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }
}

