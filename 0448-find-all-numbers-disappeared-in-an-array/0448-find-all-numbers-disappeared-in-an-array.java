class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
    TreeSet<Integer> s = new TreeSet<>();
    for (int num : nums) {
        s.add(num);
    }
    
    List<Integer> result = new ArrayList<>();
    for (int i = 1; i <= nums.length; i++) {
        if (!s.contains(i)) {
            result.add(i);
        }
    }
    return result;
}
}