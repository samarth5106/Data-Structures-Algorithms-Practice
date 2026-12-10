class Solution {
   public int ans=0;
    void allnodes(TreeNode nd,int targt){
     if(nd==null) return;
      ans+=count(nd,targt,0);
      allnodes(nd.left,targt);
      allnodes(nd.right,targt);
      return ;
    }
    int count(TreeNode nd, int targt, long sum){
        if(nd==null) return 0;
        int val=0;
        if(sum+nd.val==targt) val++;
        int left=0;
      
        left=count(nd.left,targt,sum+nd.val);

        
        int right=0;
        right=count(nd.right,targt,sum+nd.val);

        return left+right+val;

    }

    public int pathSum(TreeNode root,int targetSum) {
        //HashMap<Integer,Integer> mp=new HashMap<>();
        if(root==null) return 0;
        allnodes(root,targetSum);
        return ans;
       
        //return val;
    }
}
