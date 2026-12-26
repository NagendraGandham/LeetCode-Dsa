class Solution {
    public int myAtoi(String s) {
        s=s.trim();
        if(s.length()<=0){
            return 0;
        }
        StringBuilder string=new StringBuilder(s);
        int sign=1;
        if(string.length()>0 &&string.charAt(0)=='-'){
            sign=-1;
            string.deleteCharAt(0);
        }
        else if(string.length()>0 &&string.charAt(0)=='+'){
            string.deleteCharAt(0);
        }
        while(string.length()>0 && string.charAt(0)=='0'){
            string.deleteCharAt(0);
        }
        
        int index=string.length();
        for(int i=0;i<string.length();i++){
            if(!Character.isDigit(string.charAt(i))){
                index=i;
                break;
            }
        }
        if(index<=0){
            return 0;
        }

        long num=0;
        
        for(int i=0;i<index;i++){
            num=num*10+string.charAt(i)-'0';
        
        if(num>Integer.MAX_VALUE){
            return sign==1 ? Integer.MAX_VALUE:Integer.MIN_VALUE;
        }
        
        }
        
        return (int)(sign*num);
        // return Integer.parseInt(s.toString());
    }
}