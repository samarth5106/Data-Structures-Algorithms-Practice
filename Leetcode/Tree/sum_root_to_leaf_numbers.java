class Solution {

    int solve(TreeNode nd,int val){
        if(nd.left==null&&nd.right==null) return (val*10)+nd.val;;
        int sum=0;
         val=(val*10)+nd.val;
         int left=0;
        if(nd.left!=null)left=solve(nd.left,val);
        int right=0;
        if(nd.right!=null)right=solve(nd.right,val);

       sum+=left+right;
        return sum;
    }
    public int sumNumbers(TreeNode root) {
        if(root==null) return 0;
        //if(root.left==null)
        int ans=solve(root,0);
        return ans;
    }
}
