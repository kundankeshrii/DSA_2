class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<n;i+=2){
            char c=s.charAt(i-1);
            sb.append(c);
            int x=Integer.parseInt("" +s.charAt(i));
            char temp=shift(c,x);
            sb.append(temp);
            

        }
        if(n%2==1){
            sb.append(s.charAt(n-1));
        }
        return sb.toString();
    }
    private char shift(char c,int x){
        int temp=c+x;
        return (char)(temp);
    }
}