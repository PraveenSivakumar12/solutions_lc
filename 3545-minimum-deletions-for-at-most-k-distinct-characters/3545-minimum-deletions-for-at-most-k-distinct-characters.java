
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> hs = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            hs.put(ch, hs.getOrDefault(ch, 0) + 1);
        }

        List<Integer> counts = new ArrayList<>(hs.values());

        Collections.sort(counts);

        int d = counts.size() - k;
        int ans = 0;

        if (d <= 0) {
            return 0;
        }

        for (int i = 0; i < d; i++) {
            ans += counts.get(i);
        }

        return ans;
    }
}
