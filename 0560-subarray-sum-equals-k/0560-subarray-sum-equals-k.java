class Solution {

    public int subarraySum(int[] nums, int k) {
        int sum=0;
     for(int i=0;i<nums.length;i++){
        nums[i]=nums[i]+sum;
        sum=nums[i];
     }
     HashMap<Integer,Integer> map=new HashMap<>();
     map.put(0,1);
     int count=0;
     for(int i=0;i<nums.length;i++){
        if(map.containsKey(nums[i]-k)){
            count+=map.get(nums[i]-k);
        }
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
     }
     return count;
    }
}