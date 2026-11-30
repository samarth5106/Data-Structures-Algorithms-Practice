#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
   int x;
   cin>>x;
   int p,m;
   cin>>p>>m;
   
   if(x>=5){
       x--;
   }
   int req=p*x;
   if(m>=req) cout<<"YES"<<endl;
   else cout<<"NO"<<endl;
   
    
    

}
