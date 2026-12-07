#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
    
        int n;
        cin>>n;
        vector<int> vec(n);
        for(int i=0;i<n;i++){
            cin>>vec[i];
           
        }
        //odd- green
        // even - red
        int cnt=0;
        for(int i=1;i<n;i++){
            if((vec[i]&1)==0&&(vec[i-1]&1)==1){
                cnt++;
            }
        }
        cout<<cnt<<endl;
        
        
    

}
