class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> l=new ArrayList<>();
        return combination(candidates,list,l,0,target);
    }

    public List<List<Integer>> combination(int[]  candidates,List<List<Integer>> list,List<Integer> l,int index,int target){
        if(0>target || index>=candidates.length){
            return list;
        }
        if(target==0){
            list.add(new ArrayList<>(l));
            return list;
        }

        l.add(candidates[index]);
        target-=candidates[index];
        combination(candidates,list,l,index,target);
        target+=candidates[index];
        l.remove(l.size()-1);
        index+=1;
        combination(candidates,list,l,index,target);

        return list;
    }
}