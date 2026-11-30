class Solution {
    public int findMirrorException(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int reverse = 0;
            int n = nums[i];
            boolean isReverse = false;
            while (n != 0) {
                reverse = reverse * 10 + (n % 10);
                n /= 10;
            }

            if (nums[i] == reverse) {
                continue;
            } else {
                for (int j = i - 1; j >= 0; j--) {
                    if (nums[j] == reverse) {
                        isReverse = true;
                        break;
                    }
                }

                if (isReverse == false) {
                    for (int j = i + 1; j < nums.length; j++) {
                        if (nums[j] == reverse) {
                            isReverse = true;
                            break;
                        }
                    }
                }

                if (isReverse == false) {
                    return nums[i];
                }
            }
        }

        return -1;
    }
}