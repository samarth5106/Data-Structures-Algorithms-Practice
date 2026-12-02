#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
    int t;
    cin>>t;
    while(t--){
        int n,x,y;
        cin>>n>>x>>y;
        x--;
        y--;
        vector<int> a(n);
        for(int i=0;i<n;i++){
            cin>>a[i];
        }
         vector<int> b(n);
        for(int i=0;i<n;i++){
            cin>>b[i];
        }
        long long l=min(b[x],b[y]);
        long long r=max(b[x],b[y]);
        long long sum=0;
        for(int i=0;i<n;i++){
            if(i==x||i==y) continue;
            if(b[i]>l&&b[i]<r)sum+=a[i];
        }
        long long ans=a[x]*a[y]+(a[x]+a[y])*sum;
        cout<<ans<<endl;
        
        
    }

}
