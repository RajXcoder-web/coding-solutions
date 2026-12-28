class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        int max = arr[0];
               int smax = Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                smax=max;
                max=arr[i];
            }else if(arr[i] > smax && arr[i]<max){
                smax=arr[i];
            }
           
        }
        if(smax == Integer.MIN_VALUE) {
                    return -1;
        }
        return smax;
    }
}