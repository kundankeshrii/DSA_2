class Solution {
    int mod=1000000007;
    public int maximumPowerValue(int n) {
        int bestI=1;
        int bestJ=n-1;
        double max=-1.0;
        for(int i=0;i<=n;i++) {
            int j=n-i;
            double temp=j*Math.log(i);
            if(temp>max){
                max=temp;
                bestI=i;
                bestJ=j;
            }
        }
        return (int)pow(bestI,bestJ);
    }
    private long pow(long a,long b){
        if(b==0) return 1;
        long half=pow(a,b/2);
        long result=(half*half)%mod;
        if(b%2==1){
            result=(result*a)%mod;
        }
        return result;
    }
}