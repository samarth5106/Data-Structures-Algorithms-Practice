#include <bits/stdc++.h>
using namespace std;

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    int t;
    cin>>t;
    while(t--){
        int n,m;
        cin>>n>>m;
        vector<int> f(n);
        for(int i=0;i<n;i++){
            cin>>f[i];
        }
        vector<int> c(m);
        for(int i=0;i<m;i++){
            cin>>c[i];
        }
        int a=0;
        int b=0;
        int ans=0;
        char current='a';
        while(a<n&&b<m){
            if(current=='a'){
                if(c[b]<f[a]){
                    ans++;
                    b++;
                    current='b';
                }
                else{
                    a++;
                }
            }
            else{
                if(f[a]<c[b]){
                    ans++;
                    a++;
                    current='a';
                }
                else{
                    b++;
                }
            }
        }
        if(a==n&&b!=m){
            if(current=='a') ans++;
        }
        if(a!=n&&b==m){
            if(current=='b') ans++;
        }
        cout<<ans<<"\n";
    }
    return 0;
}
