class Solution {
    TreeNode traverse(TreeNode nd,TreeNode p, TreeNode q){
        if(nd==null) return null;
        if(nd==p||nd==q) return nd;

        TreeNode left=null;
        left=traverse(nd.left,p,q);
        TreeNode right=null;

        right=traverse(nd.right, p,q);

        if(left!=null&&right!=null) return nd;
        if(left!=null) return left;
        return right;



    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // that lowest node/root which has decendents p and q

        // all are unique

        // start traversal check if u get p or q
        // if i get p or q 
        // 1) uss node keniche mil skta h
        // 2) uss node ke upr 

   TreeNode ans= traverse(root,p,q);
    return ans;
    }
}
