class Solution {
    public int findKthPositive(int[] arr, int k) {
        if(arr[arr.length-1]==arr.length){
            return arr[arr.length-1]+k;
        }
        int low=0,high=arr.length-1;
          
        while(low<=high){
            int mid=low+(high-low)/2;
           
            if((arr[mid]-(mid+1))<k){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        
        }

        return low+k;
    }
}