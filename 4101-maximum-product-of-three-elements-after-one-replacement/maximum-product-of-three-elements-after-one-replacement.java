class Solution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long second = 0;

        for (int value : nums) {
            long absVal = Math.abs((long) value);
            if (absVal > first) {
                second = first;
                first = absVal;
            } else if (absVal > second) {
                second = absVal;
            }
        }
        return first * second * 100_000L;
    }
}