class Solution {
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> ans=new ArrayList<>();
        Queue<Node> q=new LinkedList<>();
        if(root==null) return ans;
        q.add(root); 
        while(!q.isEmpty()){
            int sz=q.size();
            List<Integer> al=new ArrayList<>();
            while(sz-->0){
                Node nd=q.remove();
                al.add(nd.val);
                for(int i=0;i<nd.children.size();i++){
                    q.add(nd.children.get(i));

                }
            }
            ans.add(al);
        }
        return ans;
    }
}
