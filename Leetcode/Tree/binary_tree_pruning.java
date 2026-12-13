class Solution {
    int solve(TreeNode root,int ones){
        if(root==null) return ones;
        if(root.val==1) ones++;

        int left=solve(root.left,0);
        if(left==0) root.left=null;

        
        int right=solve(root.right,0);
        if(right==0) root.right=null;

        return left+right+ones;
    }
    public TreeNode pruneTree(TreeNode root) {
       
        int onesL=solve(root.left,0);
        if(onesL==0) root.left=null;
        
        int onesR=solve(root.right,0);
        if(onesR==0) root.right=null;

        if(root.val==0&&root.left==null&&root.right==null) return null;
        return root;

    }
}
