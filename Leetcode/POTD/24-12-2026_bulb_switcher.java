class Solution {
    public int bulbSwitch(int n) {
        //turn on all
        //turn off every second -> odd indexed?
        //round 3 - toggle every thrd bulb,, even indexed start from 2

        //bulb toggle 
        // 1 to n
        // odd times -> on
        // even times->off
        //each bulb pr kitne bar toggle aaega 
        //1 2 3 4 5
        //n times= 1 to n

       // ifrom 1 to n
        //current i , from 1 to n kis kis se divide hoga
        //odd times = on
        //even times= off
        // int ans=0;
        
        // for(int i=1;i<=n;i++){
        //    //i se phle aise kitne numbers hai 1 to i that divides i
        //   
        // }


// all those numbers in n those are having odd numbers of factors'
//ex - 4-> 1,2,4 so it will stay on

       return (int)(Math.sqrt(n));

    }
}
