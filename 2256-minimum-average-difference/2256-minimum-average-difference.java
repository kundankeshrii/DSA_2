class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefix=new long[n];
        long[] suffix=new long[n];
        long preSum=0;
        for(int i=0;i<n;i++){
            preSum+=(long)nums[i];
            prefix[i]=preSum;
        }
        long PostSum=0;
        for(int i=n-1;i>=0;i--){
            suffix[i]=PostSum;
            PostSum+=(long)nums[i];
        }
        int idx=0;
        long mini=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            if((n-i-1)!=0){
                long temp=Math.abs((prefix[i]/(i+1))-(suffix[i]/(n-i-1)));
                if(mini>temp){
                    mini=temp;
                    idx=i;
                }
            }else{
                long temp=Math.abs((prefix[i]/(i+1))-suffix[i]);
                if(mini>temp){
                    mini=temp;
                    idx=i;
                }
            }
        }
        return idx;

    }
}