class Solution {
    public String digitSum(String s, int k) {
        while(s.length() > k) {
            String summation = "";

            for(int i = 0; i < s.length(); i += k) {
                String str = "";

                if(i + k < s.length()) {
                    str = s.substring(i, i + k);
                }
                else {
                    str = s.substring(i, s.length());
                }

                int sum = 0;

                for(int j = 0; j < str.length(); j++) {
                    int num = str.charAt(j) - '0';
                    sum += num;
                }

                summation += sum;
            }

            s = summation;
        }

        return s;
    }
}