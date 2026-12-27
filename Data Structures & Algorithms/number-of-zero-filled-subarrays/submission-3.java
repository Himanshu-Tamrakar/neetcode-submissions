class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long res = 0;
        int occurance = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                occurance++;
            } else {
                res += (long) occurance * (occurance + 1) / 2;
                occurance = 0;
            }
        }
        
        if (occurance > 0) {
            res += (long) occurance * (occurance + 1) / 2;
        }

        return res;
    }
}