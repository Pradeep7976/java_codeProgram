package leetcode;

import java.util.*;

class Solution {
    int ans = Integer.MIN_VALUE;

    public void longestPalindromeSubseqdp(String s, int k) {
        if (k == 0) {
            ans = Math.max(ans, longestPalindromeSubseq(s));
            return;
        }
        ans = Math.max(ans, longestPalindromeSubseq(s));
        char[] charr = s.toCharArray();
        if (s.equals("acced"))
            System.out.println(2);
        if (s.equals("accec"))
            System.out.println(2);

        for (int i = 0; i < charr.length; i++) {
            char ch = charr[i];
            charr[i] = (char) ((ch - 'a' + 1) % 26 + 'a');
            String next = new String(charr);
            longestPalindromeSubseqdp(next, k - 1);

            charr[i] = (char) ((ch - 'a' - 1 + 26) % 26 + 'a');
            String prev = new String(charr);
            longestPalindromeSubseqdp(prev, k - 1);

            charr[i] = ch;
        }
    }


    public int longestPalindromeSubseq(String s, int k) {
        longestPalindromeSubseqdp(s, k);
        return ans;
    }

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        // Base case: A single character is always a palindrome of length 1
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        // Iterate over increasing lengths of subsequences
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;

                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = 2 + dp[i + 1][j - 1]; // Characters match, extend the palindrome
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]); // Take the max from excluding one character
                }
            }
        }

        return dp[0][n - 1]; // The length of the longest palindromic subsequence
    }

    public int maxSum(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int n = nums.length;

        for (int start = 0; start < n; start++) {
            for (int end = start; end < n; end++) {
                Set<Integer> set = new HashSet<>();
                int curans = 0;

                for (int i = start; i <= end; i++) {
//                    if (nums[i] < 0) continue;
                    if (!set.contains(nums[i])) {

//                        curans = Math.max(nums[i], curans);
                        int cur = curans + nums[i];
                        curans = Math.max(cur, curans);
                        set.add(nums[i]);
                    }
                }
                ans = Math.max(curans, ans);

            }
        }

        if (ans == 0) {
            ans = Arrays.stream(nums).max().getAsInt();
        }
        return ans;
    }


    public List<Integer> solveQueries(int[] nums, int[] queries) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.get(nums[i]).add(i);
            } else {
                map.put(nums[i], new ArrayList<>());
                map.get(nums[i]).add(i);
            }
        }
        for (int num : queries) {
            int curInd = num;
            int findnum = nums[curInd];
            List<Integer> idxs = map.get(findnum);
            if (idxs.size() == 1) {
                ans.add(-1);
                continue;
            }
            int curmin = Integer.MAX_VALUE;
            for (int idx : idxs) {
                if (idx == curInd) continue;
                if (curInd < idx) {
                    curmin = Math.min(curmin, idx - curInd);
                    int b = (nums.length - idx) + curInd;
                    curmin = Math.min(curmin, b);

                } else {
                    int b = (nums.length - curInd) + idx;
                    curmin = Math.min(curmin, b);
                    curmin = Math.min(curmin, Math.abs(idx - curInd));
                }
            }
            ans.add(curmin);
        }
        return ans;
    }

}

public class WeeklyContest {


    public static void main(String[] args) {
        int nums[] = {2, 10, 20, 20, 20};
        int nums1[] = {1, 4, 2};
        Solution cp = new Solution();
//        System.out.println(cp.longestPalindromeSubseq("eq", 23));
//        System.out.println(cp.maxSum(nums));
        System.out.println(cp.solveQueries(nums, nums1));
    }

}
