class Solution {
    public int bulbSwitch(int n) {
        return sqrt(n);
    }
    private int sqrt(int n){
        int ans=0;
        for(int i=0;i*i<=n;i++){
            if(i*i==n){
                ans=i;
                break;
            }else{
                ans=i;
            }
        }
        return ans;
    }
}