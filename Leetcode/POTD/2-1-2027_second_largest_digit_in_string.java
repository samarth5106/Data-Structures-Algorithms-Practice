class Solution {
    public int secondHighest(String s) {
        int secmaxi=-1;
        int maxi=-1;
        int first=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)<97){
                int num=s.charAt(i)-'0';
                first++;
                if(maxi<num){
                    secmaxi=maxi;
                    maxi=num;
                }
                else{
                   if(Math.max(secmaxi,num)!=maxi){
                    secmaxi=Math.max(secmaxi,num);
                   }
                }
            }
        }
        if(first<=1) return -1;
        return secmaxi;
    }
}
