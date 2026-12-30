class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> hst= new HashMap<>();
        for(int i=0;i<arr.length;i++){
            hst.put(arr[i],hst.getOrDefault(arr[i],0)+1);
        }
        for (int i = 0; i < arr.length; i++) {
            if (hst.get(arr[i]) == 1) {
                k--;
                if (k == 0) {
                    return arr[i];
                }
            }
        }
        return "";
    }
}