class Solution {
    TreeNode ans=new TreeNode();
    void preorder(TreeNode nd){
        if(nd==null) return ;
        //TreeNode ans=new TreeNode(nd);
        TreeNode temp=new TreeNode(nd.val);
        ans.right=temp;
        ans=ans.right;
        preorder(nd.left);
        preorder(nd.right);
        return ;
    }

    public void flatten(TreeNode root) {
        if(root==null) return;
        if(root.left==null&&root.right==null) return ;
        ans.val=-101;
        TreeNode ptr=ans;
        preorder(root);
        ptr=ptr.right.right;
        root.left=null;
        root.right=null;
        while(ptr!=null){
            root.right=ptr;
            ptr=ptr.right;
            root=root.right;
        }
    }
}
