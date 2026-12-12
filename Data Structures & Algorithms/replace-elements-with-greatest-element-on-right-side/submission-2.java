class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int right_max = -1;
        int temp;

        for (int i = n-1; i >= 0; i--) {
            temp = arr[i];
            arr[i] = right_max;
            right_max = Math.max(right_max, temp);
        }

        return arr;
    }
}