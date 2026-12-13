class Solution {
    void traverse(TreeNode root, ArrayList<Integer> al){
        if(root==null) return;
        if(root.left==null&&root.right==null) al.add(root.val);
        traverse(root.left,al);
        traverse(root.right,al);
        return ;

    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> al1=new ArrayList<>();
        ArrayList<Integer> al2=new ArrayList<>();
        traverse(root1,al1);
        traverse(root2,al2);
        return al1.equals(al2);
        
    }
}
