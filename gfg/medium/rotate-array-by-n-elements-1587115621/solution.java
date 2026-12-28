class Solution {
    public void rotateArr(int arr[], int d) {
        // code here
        int [] temp=new int[arr.length];
        
        d=d%arr.length;
        for(int i=0;i<arr.length;i++){
            temp[i]=arr[(i+d)%arr.length];
        }
        
        for(int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }
    }
}