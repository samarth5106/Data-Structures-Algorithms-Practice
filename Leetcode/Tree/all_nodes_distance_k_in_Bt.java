class Solution {
    int traverse (TreeNode nd, HashMap<TreeNode,TreeNode> mp,int maxi){
        if(nd==null) return 0;
        int left=0;
        int right=0;
        if(nd.left!=null){
            mp.put(nd.left,nd);
            left=traverse(nd.left,mp,Math.max(nd.val,maxi));
        }
        if(nd.right!=null){
            mp.put(nd.right,nd);
            right=traverse(nd.right,mp,Math.max(nd.val,maxi));
        }
        return Math.max(nd.val,Math.max(left,right));

    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans=new ArrayList<>();
        //int cnt=0;
        HashMap<TreeNode,TreeNode> mp=new HashMap<>();
        //treating target as root then kth level pr jitne nodes honge add them in ans
       int maxi= traverse(root,mp,0);

        Queue<TreeNode> q=new LinkedList<>();
        q.add(target);
        int[] visited=new int[maxi+1];
        visited[target.val]=1;
        int level=-1;
        while(!q.isEmpty()){
            level++;
            int sz=q.size();

            for(int i=0;i<sz;i++){
                if(level==k){
                    ans.add(q.remove().val);
                    continue;
                }
                TreeNode nd=q.remove();
                if(nd.left!=null&&visited[nd.left.val]==0){
                    q.add(nd.left);
                    visited[nd.left.val]=1;
                } 
                if(nd.right!=null&&visited[nd.right.val]==0){
                    q.add(nd.right);
                    visited[nd.right.val]=1;
                }
                if(mp.containsKey(nd)){
                    if(visited[mp.get(nd).val]==0){
                        visited[mp.get(nd).val]=1;
                        q.add(mp.get(nd));
                    }
                }
            }
        }
        return ans;

        
        
    }
}
