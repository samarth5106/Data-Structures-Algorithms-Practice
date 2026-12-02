#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        string s;
        cin>>s;
     
        int ans=0;
        int i=0;
        int cnt=1;
        for(int i=1;i<n;i++){
        if(s[i]==s[i-1]){
            cnt++;
            if(cnt==3){
                ans++;
                cnt=0;
            }
        }
        else cnt=1;
        }
        cout<<ans<<endl;
    }

}
