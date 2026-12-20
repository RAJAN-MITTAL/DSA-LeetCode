class Solution {
    public String longestCommonPrefix(String[] strs) {
        String str = strs[0];
        for(int i=1;i<strs.length;i++){
            str=common(str,strs[i]);
            if(strs.length==0){
                return str;
            }
        }
        return str;
    }
    public String common(String str1, String str2){
        StringBuilder sb= new StringBuilder();
        int i=0;
        int k=Math.min(str1.length(),str2.length());
        while(i<k){
            if(str1.charAt(i)==str2.charAt(i)){
               sb.append(str1.charAt(i));
            }else{
                return sb.toString();
            }
            i++;
        }
        return sb.toString();
    }
}