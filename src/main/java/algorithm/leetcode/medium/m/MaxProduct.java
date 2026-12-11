package algorithm.leetcode.medium.m;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

public class MaxProduct {

    /**
     * 3732. 一次替换后的三元素最大乘积
     * 3 <= nums.length <= 10^5
     * -10^5 <= nums[i] <= 10^5
     */
    public long maxProduct3732(int[] nums) {
        long m1 = 0;
        long m2 = 0;
        for (int num : nums) {
            int abs = Math.abs(num);
            if (abs >= Math.abs(m1)) {
                m2 = m1;
                m1 = num;
            } else if (abs > Math.abs(m2)) {
                m2 = num;
            }
        }
        long l = m1 * m2;
        if (l == 0) return 0;
        if (l > 0) return l * 100000;
        return l * -100000;
    }

    // 2 <= words.length <= 1000
    public int maxProduct(String[] words) {
        Arrays.sort(words, Comparator.comparingInt(String::length));
        int length = words.length;
        int[][] arr = new int[length][26];
        for (int i = 0; i < length; i++) {
            arr[i] = convert(words[i]);
        }
        int ans = 0;
        for (int i = length-1; i > 0; i--) {
            int[] n1 = arr[i];
            if (words[i].length() * words[i-1].length() <= ans) {
                break;
            }
            for (int j = i-1; j >= 0; j--) {
                int multi = words[i].length() * words[j].length();
                if (multi > ans) {
                    int[] n2 = arr[j];
                    boolean hasCommon = false;
                    for (int k = 0; k < 26; k++) {
                        if (n1[k] == 1 && n2[k] == 1) {
                            hasCommon = true;
                            break;
                        }
                    }
                    if (!hasCommon) {
                        ans = multi;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        return ans;
    }

    public int[] convert(String word) {
        int[] array = new int[26];
        for (char c : word.toCharArray()) {
            array[c - 'a'] = 1;
        }
        return array;
    }

    // 题号 318 最大单词长度乘积 尝试方法2, 实际提交结果没提升，题解提供的思路是位运算
    // 把出现的字符表示为01串，然后 & 运算，为0即没有相同字符
    public int maxProduct2(String[] words) {
        Arrays.sort(words, Comparator.comparingInt(String::length));
        int length = words.length;
        int max = 0;
        for (int i = length-1; i > 0; i--) {
            for (int j = i-1; j >= 0; j--) {
                int length1 = words[i].length();
                int length2 = words[j].length();
                if (length1 * length2 > max) {
                    if (check(words[i],words[j])) {
                        max = Math.max(max, length1 * length2);
                    }
                } else {
                    break;
                }
            }
        }
        return max;
    }

    // 题号 318 最大单词长度乘积
    public int maxProduct3(String[] words) {
        int max = 0;
        int length = words.length;
        for (int i = 0; i < length; i++) {
            for (int j = i+1; j < length; j++) {
                int length1 = words[i].length();
                int length2 = words[j].length();
                if (length1 * length2 > max) {
                    if (check(words[i],words[j])) {
                        max = Math.max(max, length1 * length2);
                    }
                }
            }
        }
        return max;
    }

    public boolean check(String s1, String s2) {
        Set<Character> set = new HashSet<>();
        int length1 = s1.length();
        int length2 = s2.length();
        for (int i = 0; i < length1; i++) {
            set.add(s1.charAt(i));
        }
        for (int i = 0; i < length2; i++) {
            if (set.contains(s2.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public int maxProduct(int[] nums) {
        int length = nums.length;
        if (length == 1) {
            return nums[0];
        }
        if (nums[0] == 0) {
            int[] arr = new int[length-1];
            System.arraycopy(nums,1,arr,0,length-1);
            int i = maxProduct(arr);
            return Math.max(i,0);
        }
        for (int i = 1; i < length; i++) {
            if (nums[i] == 0) {
                int[] arr1 = new int[i];
                System.arraycopy(nums,0,arr1,0,i);
                int maxProduct1 = maxProduct(arr1);
                int[] arr2 = new int[length-i-1];
                System.arraycopy(nums,i+1,arr2,0,length-i-1);
                if (arr2.length > 0) {
                    int maxProduct2 = maxProduct(arr2);
                    maxProduct1 = Math.max(maxProduct1,maxProduct2);
                }
                return Math.max(maxProduct1,0);
            }
        }
        int[] dp = new int[length];
        dp[0] = nums[0];
        int countNegative;
        if (nums[0] < 0) {
            countNegative = 1;
        } else {
            countNegative = 0;
        }
        for (int i = 1; i < length; i++) {
            int num = nums[i];
            if (num < 0) {
                countNegative++;
            }
            dp[i] = dp[i-1]*num;
        }

        if (countNegative % 2 == 0) {
            return dp[length-1];
        }
        int max = dp[length-1];
        if (nums[0] < 0) {
            max = Math.max(dp[length-1]/nums[0],max);
        }
        for (int i = 1; i < length;i++) {
            if (nums[i] < 0) {
                max = Math.max(dp[i-1],max);
                max = Math.max(dp[length-1]/dp[i],max);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        MaxProduct maxProduct = new MaxProduct();
        System.out.println(16 == maxProduct.maxProduct(new String[]{"abcw","baz","foo","bar","xtfn","abcdef"}));
        System.out.println(4 == maxProduct.maxProduct(new String[]{"a","ab","abc","d","cd","bcd","abcd"}));
        System.out.println(maxProduct.maxProduct(new String[]{"a","aa","aaa","aaaa"}));

        System.out.println(maxProduct.maxProduct2(new String[]{"eae","ea","aaf","bda","fcf","dc","ac","ce","cefde","dabae"}));
        System.out.println(maxProduct.maxProduct(new int[]{-2,0}));
        System.out.println(maxProduct.maxProduct(new int[]{-3,-1,-1}));
        System.out.println(maxProduct.maxProduct(new int[]{0,2}));
        System.out.println(maxProduct.maxProduct(new int[]{-2}));
        System.out.println(maxProduct.maxProduct(new int[]{-2, 0, -1}));
    }
}
