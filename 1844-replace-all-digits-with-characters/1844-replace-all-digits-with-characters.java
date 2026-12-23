class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
                int ch1 = s.charAt(i-1);
                int num = s.charAt(i) - '0';
                int ch =  ch1+num;
                str.setCharAt(i,(char) ch);
            }
        return str.toString();
    }
}