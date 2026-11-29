class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        for (int num : numSet) {
            int temp = num;
            int reversed = 0;
            while (temp != 0) {
                int lastDigit = temp % 10; 
                reversed = reversed * 10 + lastDigit; 
                temp /= 10; 
            }
            if(!numSet.contains(reversed)){
                return num;
            }
        }
        return -1;
    }
}