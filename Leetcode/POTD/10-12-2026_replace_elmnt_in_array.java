class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int tochange=operations[i][0];
            int by=operations[i][1];
            
            int idx=mp.get(tochange);
            
            nums[idx]=by;
            mp.put(by,idx);
        }
        return nums;
    }
}
