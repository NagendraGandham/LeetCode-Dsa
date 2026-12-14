class Solution {
    public int maxProduct(int[] nums) {
        int suffix=1;
        int prefix=1;
        int max=nums[0];
        int n=nums.length-1;
        for(int i=0;i<=n;i++){
          
            suffix*=nums[i];
            prefix*=nums[n-i];
            System.out.println(suffix+" "+prefix);
            
            max=Math.max(max,Math.max(suffix,prefix));
              if(prefix==0){
                prefix=1;
            }
            if(suffix==0){
                suffix=1;
            }
         

        }
        return max;
    }
}