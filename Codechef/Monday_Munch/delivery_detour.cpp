#include <iostream>
#include <vector>
#include <queue>

using namespace std;

int main(){
    int t;
    cin>>t;
    while(t--){
        int n,sx,sy,ex,ey,bx,by;
        cin>>n>>sx>>sy>>ex>>ey>>bx>>by;

        vector<vector<int>> dist(n+1,vector<int>(n+1,-1));
        queue<pair<int,int>> q;

        dist[sx][sy]=0;
        q.push({sx,sy});

        int dx[]={-1,1,0,0};
        int dy[]={0,0,-1,1};

        while(!q.empty()){
            auto [x,y]=q.front();
            q.pop();

            if(x==ex&&y==ey){
                cout<<dist[x][y]<<"\n";
                break;
            }

            for(int i=0;i<4;i++){
                int nx=x+dx[i];
                int ny=y+dy[i];

                if(nx>=1&&nx<=n&&ny>=1&&ny<=n&&!(nx==bx&&ny==by)&&dist[nx][ny]==-1){
                    dist[nx][ny]=dist[x][y]+1;
                    q.push({nx,ny});
                }
            }
        }
    }
    return 0;
}
