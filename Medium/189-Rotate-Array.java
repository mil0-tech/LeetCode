package LeetCode.Medium;

class 189-Rotate-Array {

    // Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.

    // Input: nums = [1,2,3,4,5,6,7], k = 3
    // Output: [5,6,7,1,2,3,4]
    // Explanation:
    // rotate 1 steps to the right: [7,1,2,3,4,5,6]
    // rotate 2 steps to the right: [6,7,1,2,3,4,5]
    // rotate 3 steps to the right: [5,6,7,1,2,3,4]

    public int[] rotate(int[] nums, int k) {
        k %= nums.length;
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        left = 0;
        right = k - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        left = k;
        right = nums.length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        return nums;

        // int n = nums.length;
        // int[] temp = new int[k];
        // k %= n;
        // if (k == 0) {
        //     return nums;
        // }

        // // System.arraycopy(src, srcStart, dest, destStart, length)

        // System.arraycopy(nums, n - k, temp, 0, k);
        // System.arraycopy(nums, 0, nums, k, n - k);
        // System.arraycopy(temp, 0, nums, 0, k);

        // return nums;
    }
}