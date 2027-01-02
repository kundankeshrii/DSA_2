class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer>set=new TreeSet<>();
        String num="0123456789";
        for(int i=0;i<s.length();i++){
            String ch=s.charAt(i)+"";
            if(num.contains(ch)){
                set.add((int)(ch.charAt(0)-'0'));
            }
        }
        int n=set.size();
        int max=-1;
        for(int i:set){
            if(i>max){
                max=i;
            }
        }
        int ans=-1;
        for(int i:set){
            if(i<max){
                ans=i;
            }
        }
        return ans==max?-1:ans;
    }
}