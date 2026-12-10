class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       Map<Integer,Integer>mpp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mpp.put(nums[i],i);
        }
        for(int op[]:operations){
            int oldVal=op[0];
            int newVal=op[1];

            int idx=mpp.get(oldVal);
            nums[idx]=newVal;

            mpp.remove(oldVal);
            mpp.put(newVal,idx);
        }
        return nums;
    }
}