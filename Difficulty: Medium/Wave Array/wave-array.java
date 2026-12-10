class Solution {
    public void sortInWave(int arr[]) {
        // code here
        
        int temp=0;
        int i =0;
        for(i = 0; i<arr.length-1; i+=2){
            temp = arr[i];
            arr[i] = arr[i+1];
            arr[i+1]= temp;
           
        }
         
    }
}
