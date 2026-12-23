import java.util.*;

class Solution {
    public long appealSum(String s) {

        long appeal = 0;
        int n = s.length();

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 0; i < n; i++) {

            int ch = s.charAt(i) - 'a';

            long contribution = (long)(i - last[ch]) * (n - i);

            appeal += contribution;

            last[ch] = i;
        }

        return appeal;
    }
}