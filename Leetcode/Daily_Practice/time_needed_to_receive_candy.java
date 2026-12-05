class Solution {
    public int candyDistribution(int numAdult, int numChildren) {
        numChildren++;
        int t=-5;
        while(numChildren!=0){
            t+=5;
            
            int current=12;
            if(numAdult<4){
                
                current-=numAdult;
                numAdult=0;
            }
            else {
                numAdult-=4;
                current-=4;
                
            }
            
            if(numChildren>=current){
                numChildren-=current;
            }
            else if(numChildren<current){
                current-=numChildren;
                numChildren=0;
            }
            
        }
        return t;
    }
}
