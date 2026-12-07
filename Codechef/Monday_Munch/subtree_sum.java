import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static long dfs(int nd, int parent, ArrayList<ArrayList<Integer>> adj, long[] ans){
       long sum=nd;
        for(int i=0;i<adj.get(nd).size();i++){
            int child=adj.get(nd).get(i);
            if(child!=parent){
                sum+=dfs(child,nd,adj,ans);
            }
        }
        ans[nd]=sum;
        return sum;
    }
    
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n+1;i++){
            adj.add(new ArrayList<>());
        }
        int sum=0;
        for(int i=0;i<n-1;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        long[] ans=new long[n+1];
        dfs(1,0,adj,ans);
        for(int i=1;i<n+1;i++){
            System.out.print(ans[i]+" ");
        }
        
	}
}
