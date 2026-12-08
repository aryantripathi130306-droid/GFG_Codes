class Solution {
    public void reverseArray(int arr[]) {
        // code here

        //reverse array code
        //we use two pointers for it left and right 
        int left=0;
        int right=arr.length-1;

        while(left<right){
            int temp =arr[right];
             arr[right] = arr[left];
             arr[left] = temp;
           left++;
           right--;
        }

    }
}