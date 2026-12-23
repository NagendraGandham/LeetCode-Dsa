class Solution {
    public int beautySum(String s) {
        
        int ans=0;
        for(int i=0;i<s.length();i++){
            int[] frequency=new int[26];
            for(int j=i;j<s.length();j++){
                int min=Integer.MAX_VALUE;
                int max=Integer.MIN_VALUE;
                frequency[s.charAt(j)-'a']++;
                for(int k=0;k<26;k++){
                    if(frequency[k]>0){
                    if(min>frequency[k]){
                        min=frequency[k];
                    }
                    if(max<frequency[k]){
                        max=frequency[k];
                    }
                    }
                }

                ans+=max-min; 
            }
        }
        return ans;
    }
}