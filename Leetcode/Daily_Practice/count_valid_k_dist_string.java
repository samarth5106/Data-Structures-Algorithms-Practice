class Solution {
    public int countValidStrings(int n, int k) {
     
        int cnt=0;
        int i=0;
       int f=i+k;
        cnt=n-f;
        long ans=1;
        int t=0;
        for(int j=0;j<n;j++){
            if(j>=k) ans=(ans*25)%((int)(1e9)+7);
            else ans=(ans*26)%((int)(1e9)+7);
        }
        // while(t!=cnt){
        //     ans*=25;
        //     t++;
        // }
        // t=0;
        //  int rem=n-cnt;
        // while(t!=rem){
        //     ans*=26;
        //     t++;
        // }

        return (int)(ans%((int)(1e9)+7));
    }
}
