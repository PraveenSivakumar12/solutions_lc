
import java.util.*;
class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> hs = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            hs.put(nums[i],hs.getOrDefault(nums[i],0)+1);
            set.add(nums[i]);
        }
        
        ArrayList<Integer> al = new ArrayList<>(set);
        
        int max = 0;
        for(int i=0;i<al.size();i++){
            int num = hs.get(al.get(i));
            if(num>max){
                max = num;
            }
        }
        int count = 0;
        for(int i=0;i<al.size();i++){
            int num = hs.get(al.get(i));
            if(num==max){
                count+=max;
            }
        }
        return count;
    }
}
