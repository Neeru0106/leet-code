class Solution {
    public int findMirrorException(int[] nums) {
        boolean[] freq = new boolean[101];
        for (int num : nums) {
            freq[num] = true;
        }

        for (int num : nums) {
            if (num < 10) {
                continue;
            } else if (num == 100) {
                if (!freq[1]) return 100;
            } else {
                int rev = (num % 10) * 10 + (num / 10);
                if (!freq[rev]) {
                    return num;
                }
            }
        }
        return -1;
    }
}