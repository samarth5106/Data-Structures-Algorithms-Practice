class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null) return ans;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int sz=q.size();
            
            List<Integer> al=new ArrayList<>();
            while(sz-->0){
                TreeNode nd=q.remove();
                al.add(nd.val);
                if(nd.left!=null)q.add(nd.left);
                if(nd.right!=null) q.add(nd.right);
                
            }
            ans.add(al);
        }
        return ans;
    }
}
