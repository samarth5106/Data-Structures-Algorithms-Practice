class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        //even- off
        //odd - on
        List<Integer> ans=new ArrayList<>();
        int[] bbs=new int[101];
        for(int i=0;i<bulbs.size();i++){
            int val=bulbs.get(i);
            bbs[val]++;
        }
        for(int i=0;i<bbs.length;i++){
            if((bbs[i]&1)==1)ans.add(i);
        }
        return ans;
    }
}
