class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        int[] index = new int[1_000_001];

        for (int i = 0; i < nums.length; i++) {
            index[nums[i]] = i;
        }

        for (int[] operation : operations) {
            int oldNum = operation[0];
            int idx = index[oldNum];

            int num = operation[1];
            nums[idx] = num;
            index[num] = idx;
        }

        return nums;
    }
}