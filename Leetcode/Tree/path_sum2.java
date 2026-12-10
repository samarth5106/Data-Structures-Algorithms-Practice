class Solution {
     void has(TreeNode nd, int targt,int sum, List<List<Integer>> ans,List<Integer> al){
       
        if(nd.left==null&&nd.right==null){
            if(sum+nd.val==targt){
                al.add(nd.val);
                
                ans.add(new ArrayList<>(al));
                al.remove(al.size()-1);
            }
            return;
        }

        //int left=Integer.MAX_VALUE;
        if(nd.left!=null){
            al.add(nd.val);
        has(nd.left,targt,sum+nd.val,ans,al);
        al.remove(al.size()-1);
        }

        if(nd.right!=null){
        al.add(nd.val);
        has(nd.right,targt,sum+nd.val,ans,al);
        al.remove(al.size()-1);
        }
         return ;

    }
    
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null) {
           
            return ans;
        } 
        List<Integer> al=new ArrayList<>();
        has(root,targetSum,0,ans,al);
       return ans;
    }
}
