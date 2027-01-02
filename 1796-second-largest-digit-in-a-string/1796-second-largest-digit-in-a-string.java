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
        if(n>=2){
           return set.lower(set.last());
        }  
        return -1;
    }
}