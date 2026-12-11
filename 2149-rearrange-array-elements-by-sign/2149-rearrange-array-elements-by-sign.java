class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] result = new int[nums.length];
        int positiveIndex = 0;
        int negativeIndex = 1;

        for (int number : nums) {
            if (number > 0) {
                result[positiveIndex] = number;
                positiveIndex += 2;
            } else {
                result[negativeIndex] = number;
                negativeIndex += 2;
            }
        }

        return result;
    }
}