class Solution {
    TreeNode findvalid(TreeNode nd){
        while(nd.right!=null){
            nd=nd.right;
        }
        return nd;
    }
    TreeNode preorder(TreeNode nd){
        if(nd==null) return null;
        TreeNode temp=nd.right;
        //nd.right=nd.left;
        nd.right=preorder(nd.left);
        if(temp!=null){
            TreeNode noderightmost=findvalid(nd);
            noderightmost.right=preorder(temp);
        }
        nd.left=null;
        return nd;

    }
    public void flatten(TreeNode root) {
        TreeNode done=preorder(root);
        return ;
    }
}
