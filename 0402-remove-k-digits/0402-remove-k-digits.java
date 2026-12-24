class Solution {
    public String removeKdigits(String num, int k) {
        if(num.length()<=k){
            return "0";
        }
        StringBuilder stack=new StringBuilder();
        for(int i=0;i<num.length();i++){
            while(k!=0 && !stack.isEmpty() && stack.charAt(stack.length()-1)>num.charAt(i)){
                stack.deleteCharAt(stack.length()-1);
                k--;
            }
            stack.append(num.charAt(i));
        }
        while(k--!=0){
            stack.deleteCharAt(stack.length()-1);
        }
        while(stack.length()>0 && stack.charAt(0)=='0'){
            stack.deleteCharAt(0);
        }
        if(stack.isEmpty()){
            return "0";
        }
        return stack.toString();
    }
}