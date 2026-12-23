class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int count=0,currentSum=0;
        for(int i=0;i<nums.length;i++){
            currentSum += nums[i];
            int prefix = currentSum-k;
            if(map.containsKey(prefix)){
                count+=map.get(prefix);
            }
            map.put(currentSum,map.getOrDefault(currentSum,0)+1);
        }
        return count;
    }
}