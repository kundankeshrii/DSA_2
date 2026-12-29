class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int temp=0;
        int ans=0;
        for(int i=x;i<=100;i++){
            if(i<70){
                temp+=fastRate;
            }else if(i>=70){
                temp+=slowRate;
            }
            if(t-temp>=0){
                ans=i;
            }else if(t-temp<0){
                ans=i;
                break;
            } 
        }
        return ans;
    }
}