import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
       Scanner sc=new Scanner(System.in);
       int t;
       t=sc.nextInt();
       while(t-->0)
       {
          int n;
          n=sc.nextInt();
          long p;
          p=sc.nextLong();
          long[] a=new long[n];
          for(int i=0;i<n;i++){
              a[i]=sc.nextLong();
          }
          
          long[] left=new long[n];
          long[] right=new long[n];
          long mx=Long.MAX_VALUE;
          
          // left se right max barrier check
          for(int i=0;i<n;i++){
              if(a[i]==0){
                  mx=0;
              }
              else if(mx!=Long.MAX_VALUE){
                  mx=Math.max(mx,a[i]);
              }
              left[i]=mx;
          }
          
          // right se left max barrier check
          mx=Long.MAX_VALUE;
          for(int i=n-1;i>=0;i--){
              if(a[i]==0){
                  mx=0;
              }
              else if(mx!=Long.MAX_VALUE){
                  mx=Math.max(mx,a[i]);
              }
              right[i]=mx;
          }
          
          long[] ans=new long[n];
          for(int i=0;i<n;i++){
              if(a[i]==0){
                  ans[i]=0;
              }
              else{
                  long req=Math.min(left[i],right[i]);
                  ans[i]=(req+p-1)/p;
              }
          }
          StringBuilder sb=new StringBuilder();
          for(int i=0;i<ans.length;i++){
             sb.append((ans[i]+" "));
          }
          System.out.println(sb.toString());
       }
    }
}
