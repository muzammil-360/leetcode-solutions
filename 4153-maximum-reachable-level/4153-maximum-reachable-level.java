class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t>0){
            if(x<70){
                if(t<fastRate){break;}
                x++;
                t-=fastRate;
            }
            else{
                if(t<slowRate){break;}
                x++;
                t-=slowRate;
            }
        }
        if(x>100){return 100;}
        return x;
    }
}