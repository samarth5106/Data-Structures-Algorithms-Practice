class Solution {

    long lcm(long a,long b){
        //a*b=gcd*lcm

        long prdct=a*b;
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;

        }
        return prdct/a;
    }
    long countugly(long a,long b,long c,long mid){
        long ans=mid/a +mid/b + mid/c;
        ans-=mid/lcm(a,b);
        ans-=mid/lcm(a,c);
        ans-=mid/lcm(b,c);
        ans+=mid/lcm(a,lcm(b,c));
        return ans;
    }
    public int nthUglyNumber(long n, int a, int b, int c) {
        long l=1;
        long r=2000000000;
        long ans=0;
        while(l<=r){
            long mid=l+(r-l)/2;
            if(countugly(a,b,c,mid)>=n){
                ans=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return (int)ans;
    }
}
