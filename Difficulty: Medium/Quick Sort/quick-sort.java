class Solution {
    public void quickSort(int[] arr, int low, int high) {
        if(low  >= high){
            return;
        }
        int index = partition(arr, low, high);
        quickSort(arr,low, index-1);
        quickSort(arr, index+1, high);
        
    }

    private int partition(int[] arr, int low, int high) {
        
        int pivot = arr[high];
        int j = low;
        int i = low - 1;
        while(j < high){
            if(arr[j] <= pivot){
                i++;
                swap(arr, i, j);
            }
            j++;
        }
        swap(arr, i+1, high);
        return i+1;
        
    }
    public static void swap(int[] arr, int low, int high){
        int temp = arr[low];
        arr[low] = arr[high];
        arr[high] = temp;
    }
    
}