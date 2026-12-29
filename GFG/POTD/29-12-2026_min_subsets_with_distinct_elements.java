class Solution {
    public int minSubsets(int[] arr) {
        java.util.HashMap<Integer, Integer> freq = new java.util.HashMap<>();
        int maxFreq = 0;
        for (int num : arr) {
            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);
            if (count > maxFreq) {
                maxFreq = count;
            }
        }
        return maxFreq;
    }
}
