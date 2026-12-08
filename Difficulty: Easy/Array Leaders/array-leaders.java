class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        ArrayList<Integer> result = new ArrayList<>();
        int n = arr.length;

        // The rightmost element is always a leader
        int maxRight = arr[n - 1];
        result.add(maxRight);

        // Traverse from right to left
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= maxRight) {
                maxRight = arr[i];
                result.add(maxRight);
            }
        }

        // Reverse to restore original left-to-right order
        Collections.reverse(result);
        return result;
    }
}