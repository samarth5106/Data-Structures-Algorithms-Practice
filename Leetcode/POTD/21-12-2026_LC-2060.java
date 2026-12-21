
import java.util.*;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        HashSet<String> seen=new HashSet<>();
        return check(s1,0,s2,0,0,seen);
    }

    public boolean check(String s1,int i,String s2,int j,int diff,HashSet<String> seen) {

        if(i==s1.length() && j==s2.length())
            return diff==0;

        String key=i+","+j+","+diff;

        if(seen.contains(key))
            return false;

        seen.add(key);

        // Case 1: Number in s1
        if(i<s1.length() && s1.charAt(i)>=48 && s1.charAt(i)<=57) {
            int val=0;

            for(int k=i;k<s1.length() && k<i+3;k++) {
                if(s1.charAt(k)>=97 && s1.charAt(k)<=122)
                    break;

                val=val*10+(s1.charAt(k)-'0');

                if(check(s1,k+1,s2,j,diff+val,seen))
                    return true;
            }
        }

        // Case 2: Number in s2
        if(j<s2.length() && s2.charAt(j)>=48 && s2.charAt(j)<=57) {
            int val=0;

            for(int k=j;k<s2.length() && k<j+3;k++) {
                if(s2.charAt(k)>=97 && s2.charAt(k)<=122)
                    break;

                val=val*10+(s2.charAt(k)-'0');

                if(check(s1,i,s2,k+1,diff-val,seen))
                    return true;
            }
        }

        // Case 3: s1 has extra wildcard characters
        if(diff>0) {
            if(j<s2.length() && s2.charAt(j)>=97 && s2.charAt(j)<=122)
                return check(s1,i,s2,j+1,diff-1,seen);
        }

        // Case 4: s2 has extra wildcard characters
        else if(diff<0) {
            if(i<s1.length() && s1.charAt(i)>=97 && s1.charAt(i)<=122)
                return check(s1,i+1,s2,j,diff+1,seen);
        }

        // Case 5: Both are characters
        else {
            if(i<s1.length() && j<s2.length() &&
               s1.charAt(i)>=97 && s1.charAt(i)<=122 &&
               s2.charAt(j)>=97 && s2.charAt(j)<=122) {

                if(s1.charAt(i)==s2.charAt(j))
                    return check(s1,i+1,s2,j+1,0,seen);
            }
        }

        return false;
    }
}
