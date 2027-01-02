// LeetCode 496 - Next Greater Element I
// Approach: Brute Force
// Time Complexity: O(m * n)
// Auxiliary Space Complexity: O(1)

class Solution {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        int[] result = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {

            result[i] = -1;

            for (int j = 0; j < nums2.length; j++) {

                if (nums1[i] == nums2[j]) {

                    for (int k = j + 1; k < nums2.length; k++) {

                        if (nums2[k] > nums1[i]) {

                            result[i] = nums2[k];
                            break;
                        }
                    }

                    break;
                }
            }
        }

        return result;
    }
}
