class Solution(object):
    def isBalanced(self, root):
        def check_height(node):
            # Base case: an empty tree is balanced and has height 0
            if not node:
                return 0
            
            left_height = check_height(node.left)
            if left_height == -1: return -1 # Left subtree is unbalanced
            
            right_height = check_height(node.right)
            if right_height == -1: return -1 # Right subtree is unbalanced
            
            # Check the balance condition for the current node
            if abs(left_height - right_height) > 1:
                return -1 # Current node makes the tree unbalanced
            
            # If balanced, return the height of the current node
            return max(left_height, right_height) + 1
        
        # If check_height returns -1, the tree is unbalanced
        return check_height(root) != -1
