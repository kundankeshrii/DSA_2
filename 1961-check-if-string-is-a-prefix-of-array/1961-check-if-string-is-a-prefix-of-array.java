class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        String str="";
        for(int i=0;i<words.length;i++){
            if(str.length()<s.length()){
                str=str+words[i];
            }
        }
        if(s.length()!=str.length()) return false;
        boolean flag=true;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            char d=str.charAt(i);
            if(c!=d){
                flag=false;
            }
        }
        if(flag){
            return true;
        }else{
            return false;
        }
    }
}