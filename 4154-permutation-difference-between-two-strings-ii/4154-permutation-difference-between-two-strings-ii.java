class Solution {
    public long findPermutationDifference(String s, String t) {
        List<List<Integer>>listS=new ArrayList<>();
        List<List<Integer>>listT=new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            listS.add(new ArrayList<>());
            listT.add(new ArrayList<>());
        }

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int idx=(ch-'a');
            listS.get(idx).add(i);
        }
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            int idx=(ch-'a');
            listT.get(idx).add(i);
        }
        long ans=0;
        for(int i=0;i<26;i++){
            for(int j=0;j<listS.get(i).size();j++){
                int diff=Math.abs(listS.get(i).get(j)-listT.get(i).get(j));
                ans+=diff;
            }
        }
        return ans;
        
    }
}