class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder(s);

        boolean gotit=true;

        while(gotit){
            int i=0;
            gotit=false;
            while(i<sb.length()-1){
             char c1=sb.charAt(i);
             char c2=sb.charAt(i+1);

            if(Math.abs((c1-'a')-(c2-'a'))==1||Math.abs(c1-'a'-(c2-'a'))==25) {
                gotit=true;
                sb.deleteCharAt(i+1);
                sb.deleteCharAt(i);
                i=Math.max(i-2,-1);
            }
            i++;
        }
        }

        return sb.toString();
    }
}
