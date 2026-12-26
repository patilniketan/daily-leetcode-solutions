/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer>inOrderIndexMap=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            inOrderIndexMap.put(inorder[i], i);
        }
        return splitTree(preorder, inOrderIndexMap, 0, 0, inorder.length-1);
    }
    public TreeNode splitTree(int[] preorder, HashMap<Integer, Integer>inOrderIndexMap, int rootIndex, int leftIndex, int rightIndex){
        TreeNode root=new TreeNode(preorder[rootIndex]);
        int mid=inOrderIndexMap.get(preorder[rootIndex]);
        if(mid>leftIndex){
            root.left=splitTree(preorder, inOrderIndexMap, rootIndex+1, leftIndex, mid-1);
        }
        if(mid<rightIndex){
            root.right=splitTree(preorder, inOrderIndexMap, rootIndex+mid-leftIndex+1, mid+1, rightIndex);
        }
        return root;
        
    }
}