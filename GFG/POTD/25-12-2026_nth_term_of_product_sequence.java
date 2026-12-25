class Solution {
    private long modPow(long base, long exp, long mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
    public int findNthTerm(int n, int[] arr) {
        // code here
        int k=arr.length;
        int prdct=1;
        int[] ans=new int[n+1];
        int l=0;
        long mod=(int)1e9+7;
        for(int i=0;i<=n;i++){
            if(i<k){
                ans[i]=arr[i];
                prdct = (int) (((long) prdct * arr[i]) % mod);
            }
            
            else{
                ans[i]=prdct;
                prdct = (int) (((long) prdct * ans[i]) % mod);
                prdct = (int) (((long) prdct * modPow(ans[l], mod - 2, mod)) % mod);
                l++;
            }
        }
        return ans[n];
    }
}

