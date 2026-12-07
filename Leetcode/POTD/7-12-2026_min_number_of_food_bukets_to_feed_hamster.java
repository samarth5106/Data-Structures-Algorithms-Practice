class Solution {
    public int minimumBuckets(String s) {
        //if all H
        // if >=3 consecutive hamster
        // if consecutive haster from 0 index or at end index
        int cnt=0;
        int i=0;
        //bs
        //greedy
        // sliding / 2 ptr
        StringBuilder sb=new StringBuilder(s);
        int n=s.length();
        if(n==1){
            if(s.charAt(0)=='H') return -1;
            return 0;
        }
        if(s.charAt(0)=='H'&&s.charAt(1)=='H') return -1;

        if(s.charAt(n-2)=='H'&&s.charAt(n-1)=='H') return -1;
        if(s.charAt(0)=='H'){
            cnt++;
            sb.setCharAt(1,'F');
        }
        if(sb.charAt(n-1)=='H'&&sb.charAt(n-2)!='F'){
            cnt++;
            sb.setCharAt(n-2,'F');
        }

        i=1;
        while(i<s.length()-1){
            if(s.charAt(i)=='H'){
                int left=i-1;
                int right=i+1;
                if(sb.charAt(left)=='F'){
                    i++;
                    continue;
                }
                else{
                    if(sb.charAt(left)=='H'&&sb.charAt(right)=='H') return -1;
                    if(sb.charAt(right)=='H'){
                        sb.setCharAt(left,'F');
                        cnt++;
                    }
                    else if(sb.charAt(right)!='F'){ sb.setCharAt(right,'F');cnt++;}
                }

            }
            i++;
        }

        return cnt;
    }
}
