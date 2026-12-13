class Solution {
    public String replaceDigits(String s) {
      StringBuilder sb=new StringBuilder();
      
      for(int i=0;i<s.length();i++){
        if(s.charAt(i)>=97) {sb.append(s.charAt(i));
        continue;}
        char c=s.charAt(i-1);
        char num=s.charAt(i);
        int val=num-'0';
        sb.append((char)(c+val));
      }  
      return sb.toString();
    }
}
