class Solution {
    int diff(TreeNode root,int minv,int maxv){
        if(root==null) return Math.abs(minv-maxv);

        minv=Math.min(minv,root.val);
        maxv=Math.max(maxv,root.val);

        int l=diff(root.left,minv,maxv);
        int r=diff(root.right,minv,maxv);
        return Math.max(l,r);
    }
    public int maxAncestorDiff(TreeNode root) {
        return diff(root,root.val,root.val);
        
    }
}

