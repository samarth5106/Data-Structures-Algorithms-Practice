class Solution {
    int solve(TreeNode root){
      
      int right=Integer.MAX_VALUE;
      if(root.right!=null) right=solve(root.right);

      int left=Integer.MAX_VALUE;
      if( root.left!=null) left=solve(root.left);

      if(left==Integer.MAX_VALUE&&right==Integer.MAX_VALUE) return 1;

      return 1+Math.min(left,right);

    }

    public int minDepth(TreeNode root) {
        if(root==null) return 0;
       

        return solve(root);
       
    }
}
