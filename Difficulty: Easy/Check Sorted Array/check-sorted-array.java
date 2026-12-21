class Solution {
    public boolean isSorted(int[] arr) {
        return fun(arr, 0);
    }
    
    public static boolean fun(int[] arr, int i){
        if(i == arr.length) return true;
        
       if(i > 0 && arr[i] < arr[i-1]){
           return false;
       }
        
        return fun(arr, i+1);
    }
}