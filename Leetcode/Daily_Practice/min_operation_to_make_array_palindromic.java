class Solution {
    public int minOperations(int[] nums) {
       Map<Integer,List<Integer>> adj=new HashMap<>();
for(int x:nums){
    adj.putIfAbsent(x,new ArrayList<>());
}

int unique=adj.size();
int n=nums.length;

for(int i=0;i<n/2;i++){
    int nd1=nums[i];
    int nd2=nums[n-i-1];
    adj.get(nd1).add(nd2);
    adj.get(nd2).add(nd1);
}

Set<Integer> visited=new HashSet<>();
int components=0;

for(int start:adj.keySet()){
    if(!visited.contains(start)){
        components++;
        Queue<Integer> q=new LinkedList<>();
        q.add(start);
        visited.add(start);
        
        while(!q.isEmpty()){
            int nd=q.remove();
            for(int k=0;k<adj.get(nd).size();k++){
                int nxt=adj.get(nd).get(k);
                if(!visited.contains(nxt)){
                    q.add(nxt);
                    visited.add(nxt);
                }
            }
        }
    }
}

return unique-components;
        
    }
}
