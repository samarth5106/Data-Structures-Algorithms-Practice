class Solution {
    int has(TreeNode nd, int targt,int sum){
       
        if(nd.left==null&&nd.right==null) return sum+nd.val;

        int left=Integer.MAX_VALUE;
        if(nd.left!=null)left=has(nd.left,targt,sum+nd.val);
       
        int right=Integer.MAX_VALUE;
        if(nd.right!=null)right=has(nd.right,targt,sum+nd.val);

        if(left==targt||right==targt) return targt;
        return Integer.MAX_VALUE;


    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null) return false;
        int val=has(root,targetSum,0);
        return val==targetSum;
    }
}
