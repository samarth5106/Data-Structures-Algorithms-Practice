#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        vector<int> lamp(n+1);
        for(int k=1;k<=n;k++){
            for(int i=1;i<=n;i++){
                if(i%k==0){
                    if(lamp[i]==0){
                        lamp[i]=1;
                    }
                    else{
                        lamp[i]=0;
                        // if(i+1<=n){
                        //     if(lamp[i+1]==0) lamp[i+1]=1;
                        //     else lamp[i+1]=0;
                        // }
                    }
                }
            }
            if(lamp[k]==1){
                if(k+1<=n){
                    if(lamp[k+1]==0) lamp[k+1]=1;
                    else lamp[k+1]=0;
                }
            }
        }
        int cnt=0;
        for(int i=1;i<=n;i++){
            if(lamp[i]==1) cnt++;
        }
        cout<<cnt<<endl;
        
        
    }

}
