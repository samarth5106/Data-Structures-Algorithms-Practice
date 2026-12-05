class Solution {
    public String decryptMessage(String s) {
        StringBuilder sb=new StringBuilder();
        int i=0;
        int n=s.length();
        while(i<n){
            int strt=i;
            while(i<n&&s.charAt(i)!='#') i++;
            int end=i;
            i++;
            int j=i;
            while(j<n&&s.charAt(j)!=' ')j++;
            String sub=s.substring(i,j);
            int val=Integer.parseInt(sub);
            int shift=val%26;
            
            for(int k=strt;k<end;k++){
            char c=s.charAt(k);
            int current_ascii=(c-'a');
            int f=(current_ascii-shift+26)%26;
            sb.append((char)('a'+f));
            }
            if(j<n){ sb.append(' '); i=j+1;}
            else i=j;
            
        }
        return sb.toString();
    }
}
