class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> l=new ArrayList<>();

        return subset(nums,l,list,0);
    }
    public List<List<Integer>> subset(int[] nums,List<Integer> l,List<List<Integer>> list,int index){
        if(index==nums.length){
            list.add(new ArrayList<>(l));
            return list;
        }
        l.add(nums[index]);
        index++;
        subset(nums,l,list,index);
        l.remove(l.size()-1);
        subset(nums,l,list,index);

        return list;
    }
}