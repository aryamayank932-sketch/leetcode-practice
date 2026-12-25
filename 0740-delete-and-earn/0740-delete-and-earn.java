class Solution {
    public int deleteAndEarn(int[] nums) {
        int max = 0;

        for(int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }

        int[] arr = new int[max + 1];

        for(int i = 0; i < nums.length; i++) {
            arr[nums[i]] += nums[i];
        }

        int a = 0;
        int b = 0;

        for(int i = 0; i <= max; i++) {
            int c = Math.max(b, a + arr[i]);
            a = b;
            b = c;
        }

        return b;
    }
}