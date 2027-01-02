class Solution {
    public int scoresSum(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i=0;i<n;i++){
            Map<Integer,Integer>mpp=new HashMap<>();
            while(nums[i]>0){
                int rem=nums[i]%10;
                mpp.put(rem,mpp.getOrDefault(rem,0)+1);
                nums[i]/=10;

            }
            for(Map.Entry<Integer,Integer>e:mpp.entrySet()){
                if(e.getValue()>1){
                    sum+=e.getValue()*e.getKey();
                }
            }
        }
        return sum;
    }
}