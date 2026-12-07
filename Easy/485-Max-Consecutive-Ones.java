package LeetCode.Easy;

class 485-Max-Consecutive-Ones {

    // Given a binary array nums, return the maximum number of consecutive 1's in the array.

    // Input: nums = [1,1,0,1,1,1]
    // Output: 3
    // Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.

    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0, max = -1;
        if (nums.length == 0) {
            return 0;
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;
            } else {
                count = 0;
            }
            max = Math.max(max, count);
        }
        return max;

        // int count = 0, max = -1;
        // for (int i = 0; i < nums.length; i++) {
        //     if (nums[i] == 1) {
        //         count++;
        //     } else {
        //         count = 0;
        //     }
        //     if (max < count) {
        //         max = count;
        //     }
        // }
        // return max;
    }
}