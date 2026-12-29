class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] copy = Arrays.copyOf(nums,nums.length);
        Arrays.sort(copy);
        HashMap<Integer,Integer> hs = new HashMap<>();
        for(int i=0;i<copy.length;i++){
            if(hs.containsKey(copy[i])){
                continue;
            }
            else{
                hs.put(copy[i],i);
            }
        }
        int arr[] = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i] = hs.get(nums[i]);
        }
        return arr;
    }
}