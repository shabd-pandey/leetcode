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
    int maxinteger= Integer.MIN_VALUE;

    public int maxvalue(TreeNode node){
        if(node==null){
            return 0;
        }
        int leftgain=Math.max(maxvalue(node.left),0);
        int rightgain=Math.max(maxvalue(node.right),0);
        int netprice=node.val+leftgain+rightgain;

        maxinteger= Math.max(netprice,maxinteger);
        return node.val+Math.max(leftgain,rightgain);

    }
    public int maxPathSum(TreeNode root) {
        maxvalue(root);
        return maxinteger;
        
    }
}
