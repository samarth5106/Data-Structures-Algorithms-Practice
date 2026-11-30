#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
  string s;
  cin>>s;
  int cnt=0;
  for(int i=0;i<s.length();i++){
      if(s[i]=='A'||s[i]=='E'||s[i]=='I'||s[i]=='O'||s[i]=='U'){
          cnt++;
      }
  }
  int ans=1;
  cnt=s.length()-cnt;
  while(cnt!=0){
      ans*=cnt;
      cnt--;
  }
  cout<<ans<<endl;
        
    }
    


