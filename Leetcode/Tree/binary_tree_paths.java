class Solution {
    void traverse(TreeNode nd,List<String> ans, ArrayList<Integer> al){
        if(nd==null) return;
        if(nd.left==null&&nd.right==null){
           al.add(nd.val);
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<al.size();i++){
                if(i==0) sb.append(al.get(i)+"");
                else{
                    sb.append("->");
                    sb.append(al.get(i)+"");
                }
            }
            ans.add(sb.toString());
            al.remove(al.size()-1);
            return;

        }
        al.add(nd.val);
        traverse(nd.left,ans,al);
        al.remove(al.size()-1);

        al.add(nd.val);
        traverse(nd.right,ans,al);
        al.remove(al.size()-1);

        return ;

    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans=new ArrayList<>();
        ArrayList<Integer> al=new ArrayList<>();
        traverse(root,ans,al);
        return ans;
    }
}
