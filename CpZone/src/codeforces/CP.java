package codeforces;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class CP {


    public String nonDecreasing(List<Integer> a, Integer k) {
        if (k == 1 && !isSorted(a))
            return "NO";
        else
            return "True";
    }

    int getDigit(int a) {
        int ans = 0;
        while (a > 0) {
            ans += a % 10;
            a = a / 10;
        }
        return ans;
    }

    public String largestNumber(int[] nums) {
        Map<Integer, List<Integer>> mp = new TreeMap<>(Comparator.reverseOrder());
        String ans = "";
        for (int a : nums) {
            int msb = Integer.parseInt(String.valueOf(a).substring(0, 1));
            if (mp.containsKey(msb)) {
                mp.get(msb).add(a);
            } else {
                mp.put(msb, new ArrayList<>());
                mp.get(msb).add(a);
            }
        }
        for (Map.Entry<Integer, List<Integer>> entry : mp.entrySet()) {
            Collections.sort(entry.getValue(), (a, b) -> {
                int one = getDigit(a);
                int two = getDigit(b);
                if (one != two) {
                    return Integer.compare(two, one);
                } else {
                    return Integer.compare(String.valueOf(a).length(), String.valueOf(b).length());
                }
            });
        }
        for (Map.Entry<Integer, List<Integer>> entry : mp.entrySet()) {
            for (Integer ele : entry.getValue()) {
                ans += String.valueOf(ele);
            }
        }
        return ans;
    }

    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        List<String> list = new ArrayList<>(Arrays.asList(strs));
        list.sort(Collections.reverseOrder());
        int mini = Integer.MAX_VALUE;
        if (list.size() == 1)
            return list.get(0);
        for (int i = 0; i < list.size() - 1; i++) {
            int j = 0;
            String s = list.get(i);
            String t = list.get(i + 1);
            int len = Math.min(s.length(), t.length());
            while (j < len) {
                if (s.charAt(j) != t.charAt(j))
                    break;
                j++;
            }
            mini = Math.min(mini, j);
        }
        return strs[0].substring(0, mini);
    }

    class Pair {
        private final Integer i;
        private final Integer j;

        public Pair(Integer i, Integer j) {
            this.i = i;
            this.j = j;
        }

        public Integer getI() {
            return i;
        }

        public Integer getJ() {
            return j;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true; // Same reference
            if (o == null || getClass() != o.getClass()) return false; // Class check
            Pair pair = (Pair) o;
            return Objects.equals(i, pair.i) && Objects.equals(j, pair.j);
        }

        @Override
        public int hashCode() {
            return Objects.hash(i, j);
        }

        @Override
        public String toString() {
            return "Pair{" + "i=" + i + ", j=" + j + '}';
        }
    }

    class PairStruct<T, U> {
        T i;
        U j;

        public PairStruct(T i, U j) {
            this.i = i;
            this.j = j;
        }

        public String toString() {
            return "Pair{" +
                    "i=" + i +
                    ", j=" + j +
                    '}';
        }
    }

    class Triplet {
        Integer i;

        Integer j;
        Integer k;

        @Override
        public String toString() {
            return i + " " + j + " " + k;
        }

        public Triplet(Integer i, Integer j, Integer k) {
            this.i = i;
            this.j = j;
            this.k = k;
        }
    }

    public int minExtraChar(String s, String[] dictionary) {
        Set<String> dictio = new HashSet<>();
        for (String str : dictionary)
            dictio.add(str);
        StringBuilder sb = new StringBuilder(s);
        List<Pair> list = new ArrayList<>();
        int ans = s.length();

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                String sub = s.substring(i, j);
                if (dictio.contains(sub)) {
                    ans -= j - i;
                }
            }
        }
        return ans;
    }

    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        int ans = 0;
        // Map<Character,List<String>>mp=new HashMap<>();
        Set<String> hashSet = new HashSet<>();
        for (int i = 0; i < m; i++) {
            String s = String.valueOf(arr2[i]);
            for (int j = 1; j <= s.length(); j++) {
                hashSet.add(s.substring(0, j));
            }
        }
        for (int i = 0; i < n; i++) {
            String s = String.valueOf(arr1[i]);
            String t = "";
            for (int j = 0; j < s.length(); j++) {
                if (hashSet.contains(s.substring(0, j))) {
                    ans = Math.max(ans, j);
                } else
                    break;
            }
        }
        return ans;
    }

    public boolean check(int[] nums) {
        boolean acesding = false;
        int peak = -1;
        for (int i = 0; i < nums.length - 1; i++) {
            if (acesding) {
                if (nums[i] > nums[i + 1])
                    return false;
                else {
                    if (nums[i] >= peak)
                        return false;
                    if (i == nums.length - 2) {
                        return nums[i + 1] < peak;
                    }
                }
            } else {
                if (nums[i] >= nums[i + 1]) {
                    acesding = true;
                    peak = nums[i];
                }

            }
        }
        return true;
    }

    class MyCalendar {
        class Meeting {
            public int start, end;

            public Meeting(int start, int end) {
                this.start = start;
                this.end = end;
            }
        }

        List<Meeting> meetings;

        public MyCalendar() {
            meetings = new ArrayList<>();
        }

        public boolean book(int start, int end) {
            for (Meeting meeting : meetings) {
                if (meeting.end > start && end > meeting.start) {
                    return false;
                }
            }
            meetings.add(new Meeting(start, end));
            return true;
        }
    }

    private Integer getIntegerEvent(String s) {
        String[] t = s.split(":");
        int hour = Integer.parseInt(t[0]);
        int minutes = Integer.parseInt(t[1]);
        return (hour * 60) + minutes;
    }

    public boolean haveConflict(String[] event1, String[] event2) {
        Integer firststart = getIntegerEvent(event1[0]);
        Integer firstend = getIntegerEvent(event1[1]);
        Integer secondstart = getIntegerEvent(event2[0]);
        Integer secondend = getIntegerEvent(event2[1]);

        if (firstend >= secondstart && secondend >= firststart) {
            return true;
        } else {
            return false;
        }

    }

    class MyCalendarTwo {

        class Meeting {
            public int start, end;

            public Meeting(int start, int end) {
                this.start = start;
                this.end = end;
            }
        }

        List<Meeting> meetings;

        public MyCalendarTwo() {
            meetings = new ArrayList<>();
        }

        public boolean book(int start, int end) {
            int cnt = 0;
            for (Meeting meeting : meetings) {
                if (meeting.end > start && end > meeting.start) {
                    cnt++;
                }
            }
            if (cnt >= 2)
                return false;
            meetings.add(new Meeting(start, end));
            return true;
        }
    }

    /**
     * Your MyCalendarTwo object will be instantiated and called as such:
     * MyCalendarTwo obj = new MyCalendarTwo();
     * boolean param_1 = obj.book(start,end);
     */
    static class MyCalendarTwo1 {

        class Meeting {
            public int start, end;

            public Meeting(int start, int end) {
                this.start = start;
                this.end = end;
            }
        }

        List<Meeting> meetings;

        public MyCalendarTwo1() {
            meetings = new ArrayList<>();
        }

        public boolean book(int start, int end) {
            int cnt = 0;
            for (Meeting meeting : meetings) {
                if (meeting.end > start && end > meeting.start) {
                    cnt++;
                }
            }
            if (cnt >= 2)
                return false;
            meetings.add(new Meeting(start, end));
            return true;
        }
    }

    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < n; i++) {
            set.add(arr[i]);
        }

        for (int i = 0; i < n; i++) {
            if (set.contains(arr[i])) {
                ans[i] = set.headSet(arr[i]).size() + 1;
            }
        }
        return ans;
    }

    int dpcoins(int[] nums, int idx, int sum, int[][] dp) {
        if (sum == 0)
            return 0;
        if (idx == 0) {
            if (sum == nums[idx])
                return 0;
            return (int) 1e9;
        }
        if (dp[idx][sum] != -1)
            return dp[idx][sum];
        int nottake = dpcoins(nums, idx - 1, sum, dp);
        int take = (int) 1e9;
        if (sum >= nums[idx])
            take = 1 + dpcoins(nums, idx - 1, sum - nums[idx], dp);
        return dp[idx][sum] = Math.min(nottake, take);
    }

    public int minSubarray(int[] nums, int p) {
        int sum = 0;
        for (int i : nums) {
            sum += i;
        }
        if (sum % p == 0)
            return 0;
        int extra = sum % p;
        int[][] dp = new int[nums.length + 1][sum + 1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                dp[i][j] = -1;
            }
        }
        int dpcoins = dpcoins(nums, nums.length - 1, extra, dp);

        if (dpcoins >= 1e9)
            return -1;
        else
            return dpcoins;
    }

    void temp() {
        // int[] nums = {3, 1, 4, 2};
        // int dpcoins = dpcoins(nums, nums.length - 1, 4);
        // if (dpcoins >= 1e9) System.out.println(-1);
        // else System.out.println(dpcoins);
        // System.out.println(16 % 9);
        // BigInteger i = 1000000000 + 1000000000 + 1000000000;
        // System.out.println(i % new BigInteger((int) 3));
    }

    public long dividePlayers(int[] skill) {
        int n = skill.length;
        int pairs = skill.length / 2;
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += skill[i];
        }
        if (sum % pairs != 0)
            return -1;
        int pairsum = (int) sum / pairs;
        Map<Integer, Integer> mp = new HashMap<>();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int rem = pairsum - skill[i];
            if (mp.containsKey(rem)) {
                mp.put(rem, mp.get(rem) - 1);
                ans += ((long) rem * skill[i]);
                if (mp.get(rem) == 0)
                    mp.remove(rem);
            } else {
                mp.put(skill[i], mp.getOrDefault(skill[i], 0) + 1);
            }
        }
        return mp.isEmpty() ? ans : -1;
    }

    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;
        HashSet<String> sts = new HashSet<>();
        boolean ans = false;
        int s1len = s1.length();
        for (int i = 0; i < s2.length() - s1len; i++) {
            String ss = s2.substring(i, i + s1len);
            char[] temparr = ss.toCharArray();
            Arrays.sort(temparr);
            ss = new String(temparr);
            System.out.println(ss);
            sts.add(ss);
        }
        char[] temparr = s1.toCharArray();
        Arrays.sort(temparr);
        s1 = new String(temparr);
        ans = sts.contains(s1);
        return ans;
    }

    public boolean areSentencesSimilar(String s1, String s2) {
        String[] s1arr = s1.split(" ");
        String[] s2arr = s2.split(" ");
        String[] sarr;
        String[] larr;
        String ss, ls;
        if (s1arr.length > s2arr.length) {
            sarr = s2arr;
            larr = s1arr;
            ss = s2;
            ls = s1;
        } else if (s1arr.length < s2arr.length) {
            sarr = s1arr;
            larr = s2arr;
            ss = s1;
            ls = s2;
        } else {
            return s1.equals(s2);
        }
        int le = larr.length - 1;
        int se = sarr.length - 1;
        if (sarr.length == 1) {
            return sarr[0].equals(larr[0]) || sarr[se].equals(larr[le]);
        }
        if (!sarr[0].equals(larr[0]) && sarr[se].equals(larr[le])) {
            int ind = ls.indexOf(ss);
            if (ind == -1)
                return false;
            String temp = ls.substring(ind);
            return temp.equals(ss);
        } else if (sarr[0].equals(larr[0]) && !sarr[se].equals(larr[le])) {
            int ind = ls.indexOf(ss);

            if (ind == -1)
                return false;
            return ls.charAt((ind + ss.length())) == ' ';
        } else if (!sarr[0].equals(larr[0]) || !sarr[se].equals(larr[le])) {
            return false;
        }
        int l = 0;
        while (sarr[l].equals(larr[l]) && l <= se) {
            l++;
        }
        while (sarr[se].equals(larr[le]) && le > 0 && se > 0) {
            se--;
            le--;
        }
        return l > se;
    }

    public int minLength(String s) {
        int ab = 0;
        int cd = 0;
        while (ab != -1 || cd != -1) {
            ab = s.indexOf("AB");
            if (ab != -1) {
                String resstr = s.substring(0, ab);
                resstr += s.substring(ab + 2);
                s = resstr;
            }

            cd = s.indexOf("CD");
            if (cd != -1) {
                String resstr = s.substring(0, cd);
                resstr += s.substring(cd + 2);
                s = resstr;
            }
        }
        return s.length();
    }

    public int minSwaps(String s) {
        int n = s.length();
        int cnt = 0;
        int ans = Integer.MAX_VALUE;
        for (char c : s.toCharArray()) {
            if (c == ']') {
                cnt--;
                ans = Math.min(ans, cnt);
            } else
                cnt++;
        }
        if (ans == n / 2)
            return Math.abs(ans + 1);
        else
            return Math.abs(ans);
    }

    public int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        int ans = 0;
        for (char c : s.toCharArray()) {
            if (c == '(')
                st.push('(');
            else {
                if (st.empty()) {
                    ans++;
                } else if (st.peek() != '(') {
                    ans++;
                } else {
                    st.pop();
                }
            }
        }
        return st.size();
    }

    public String kthLargestNumber(String[] nums, int k) {
        Queue<String> queue = new PriorityQueue<>(
                (a, b) -> a.length() == b.length() ? a.compareTo(b) : Integer.compare(a.length(), b.length()));
        queue.addAll(Arrays.asList(nums));
        for (String s : nums) {
            if (queue.size() > k)
                queue.poll();
            queue.add(s);
        }
        return queue.poll();
    }

    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int j = 1;
        int i = 0;
        int last = nums[0];
        for (i = 1; i < n; i++) {
            if (nums[i] > last) {
                last = nums[i];
                nums[j++] = nums[i];
            }
        }
        return j;
    }

    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        int[] save = new int[k];
        int l = 0;
        // 1,2,3,4,5,6,7
        // 5,6,7,1,2,3,4
        for (int i = n - k; i < n; i++) {
            save[l++] = nums[i];
        }
        l = 0;
        for (int i = n - 1; i >= k; i--) {
            nums[i] = nums[i - k];
        }
        for (int i = 0; i < k; i++) {
            nums[i] = save[i];
        }
    }

    public void moveZeroes(int[] nums) {
        int l = 0;
        int zc = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[l++] = nums[i];
            } else {
                zc++;
            }
        }
        for (int i = l; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    public int missingNumber(int[] nums) {
        int n = 0;
        for (int i = 0; i < nums.length; i++) {
            n = i ^ nums[i];
        }
        return n;
    }

    public int maxWidthRamp(int[] nums) {
        // int n = nums.length;
        // int ans = 0;
        // int least = 0;
        // if (nums.length <= 1) return 0;
        // Stack<Integer> st = new Stack<>();
        // st.push(0);
        // for (int i = 1; i < nums.length; i++) {
        // while (!st.empty() && nums[i] <= nums[st.peek()]) {
        // st.pop();
        // }
        // if (!st.empty())
        // ans = Math.max(i - st.peek(), ans);
        // st.push(i);
        // }
        // return ans;
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] <= nums[j]) {
                    ans = Math.max(ans, (j - i));
                }
            }
        }
        return ans;
    }

    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2];
        List<Pair> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            list.add(new Pair(nums[i], i));
        }
        Collections.sort(list, (a, b) -> Integer.compare(a.i, b.i));
        int i = 0;
        int j = nums.length - 1;
        while (i < j) {
            if (list.get(i).i + list.get(j).i == target) {
                ans[0] = list.get(i).j;
                ans[1] = list.get(i).j;
            }
            int sum = list.get(i).i + list.get(j).i;
            if (sum < target)
                i++;
            else
                j--;
        }
        return ans;
    }

    public int[] rearrangeArray(int[] nums) {
        int[] pos = new int[nums.length];
        int[] neg = new int[nums.length];
        int p = 0;
        int n = 0;
        for (int num : nums) {
            if (num > 0)
                pos[p++] = num;
            else
                neg[n++] = num;
        }
        boolean pflag = true;
        p = 0;
        n = 0;
        for (int i = 0; i < nums.length; i++) {
            if (pflag) {
                nums[i] = pos[p++];
            } else {
                nums[i] = neg[n++];
            }
            pflag = !pflag;
        }
        return nums;
    }

    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            if (i > 0 && nums[i] == nums[i - 1])
                continue;
            int j = i + 1;
            int k = n - 1;
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if (sum == 0) {
                    list.add(Arrays.asList(i, j, k));
                    j++;
                    k--;
                    while (j > 0 && j < n && nums[j] == nums[j - 1])
                        j++;
                    while (k > 0 && k < n && nums[k] == nums[k + 1])
                        k--;
                } else if (sum < 0)
                    j++;
                else
                    k--;
            }
        }
        return list;
    }

    public int maxProduct(int[] nums) {
        int ans = Integer.MIN_VALUE;
        // int curprod = 1;
        // //2,3,-2,4
        // for (int i = 0; i < nums.length; i++) {
        // curprod *= nums[i];
        // ans = Math.max(curprod, ans);
        // if (curprod <= 0) curprod = 1;
        // }
        // return ans;
        for (int i = 0; i < nums.length; i++) {
            int curprod = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                curprod *= nums[j];
                ans = Math.max(ans, curprod);
            }
        }
        return ans;
    }

    public int smallestChair(int[][] times, int targetFriend) {
        List<Triplet> list = new ArrayList<>();
        for (int i = 0; i < times.length; i++) {
            list.add(new Triplet(i, times[i][0], times[i][1]));
        }
        Collections.sort(list, Comparator.comparingInt(a -> a.j));
        int max = 0;
        Map<Integer, Triplet> mp = new HashMap<>();
        for (Triplet triplet : list) {
            Integer chair = max;
            for (Map.Entry<Integer, Triplet> entry : mp.entrySet()) {
                if (entry.getValue().k < triplet.j) {
                    mp.put(entry.getKey(), triplet);
                    chair = entry.getKey();

                }
            }
            if (chair == max) {
                mp.put(max, triplet);
                max++;
            }
            if (triplet.i == targetFriend) {
                return chair;
            }
        }
        return max;
    }

    boolean intersect(Pair p1, Pair p2) {
        if (p1.i == p2.i)
            return true;
        if (p1.j < p2.i) {
            return false;
        } else {
            return p1.i < p2.j;
        }
    }

    public int minGroups(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        PriorityQueue<Integer> endTimeQueue = new PriorityQueue<>();

        for (int[] interval : intervals) {
            if (!endTimeQueue.isEmpty() && endTimeQueue.peek() < interval[0]) {
                endTimeQueue.poll();
            }

            endTimeQueue.offer(interval[1]);
        }
        return endTimeQueue.size();
    }

    public long maxKelements(int[] nums, int k) {
        Queue<Integer> queue = new PriorityQueue<>(Comparator.reverseOrder());
        for (int ele : nums) {
            queue.offer(ele);
        }
        long ans = 0;
        for (int i = 0; i < k; i++) {
            if (!queue.isEmpty()) {
                int val = queue.poll();
                ans += val;
                queue.offer((int) Math.ceil(val / 3.0));
            }
        }
        return ans;
    }

    boolean caneat(int[] arr, int cur, int h) {
        int ans = 0;
        for (int ele : arr) {
            int ceiled = (int) Math.ceil(ele / (double) cur);
            ans += ceiled;
            if (ans > h)
                return false;
        }

        return ans <= h;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int max = piles[0];
        for (int ele : piles) {
            max = Math.max(max, ele);
        }
        int low = 0;
        int high = max;
        int ans = Integer.MAX_VALUE;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (caneat(piles, mid, h)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (ans == Integer.MAX_VALUE) ? -1 : ans;
    }

    boolean getbockes(int[] nums, int days, int m, int k) {
        int cur = 0;
        int ans = 0;
        for (int ele : nums) {
            if (ele <= days) {
                cur++;
                if (cur == k) {
                    cur = 0;
                    ans++;
                }
                if (ans >= m)
                    return true;
            } else
                cur = 0;
        }
        return ans >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        BigInteger temp = BigInteger.valueOf(m * k);
        if (m * k > bloomDay.length)
            return -1;
        int low = bloomDay[0];
        int high = bloomDay[0];
        for (int ele : bloomDay) {
            low = Math.min(low, ele);
            high = Math.max(high, ele);
        }
        int ans = high;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (getbockes(bloomDay, mid, m, k)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    boolean canwedivide(int[] nums, int thr, int mid) {
        int ans = 0;
        for (int ele : nums) {
            ans += (int) Math.ceil(ele / (double) mid);
            if (ans > thr)
                return false;
        }
        return ans <= thr;
    }

    public int smallestDivisor(int[] nums, int threshold) {
        int low = nums[0];
        int high = nums[0];
        for (int ele : nums) {
            low = Math.min(low, ele);
            high = Math.max(high, ele);
        }
        int ans = high;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (canwedivide(nums, threshold, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public String removeOuterParentheses(String s) {
        int cnt = 0;
        // StringBuilder ans = new StringBuilder(s);
        // for (int i = 0; i < s.length(); i++) {
        // char cur = s.charAt(i);
        // if (cnt == 0) {
        // ans.replace(i, i + 1, "");
        // }
        // if (cur == '(') {
        // if (cnt == 0) {
        // ans.replace(i, i + 1, "");
        // }
        // cnt++;
        // } else {
        // if (cnt == 1) {
        // ans.replace(i - 1, i, "");
        // }
        // cnt--;
        // }
        //
        // }
        char[] chararr = s.toCharArray();
        for (int i = 0; i < chararr.length; i++) {
            char cur = chararr[i];
            if (cnt == 0) {
                chararr[i] = '1';
            }
            if (cur == '(') {
                if (cnt == 0) {
                    chararr[i] = '1';
                }
                cnt++;
            } else {
                if (cnt == 1) {
                    chararr[i] = '1';
                }
                cnt--;
            }
        }
        String ans = "";
        for (char c : chararr) {
            if (c != '1') {
                ans += c;
            }
        }
        return ans.toString();
    }

    public String largestOddNumber(String num) {
        String ans = "";
        long max = Long.MIN_VALUE;
        for (int i = 0; i < num.length(); i++) {
            for (int j = i + 1; j < num.length(); j++) {
                String cur = num.substring(i, j);
                long number = Long.parseLong(cur);
                if (number % 2 != 0) {
                    if (number > max) {
                        max = number;
                        ans = cur;
                    }
                }
            }
        }
        return ans;
    }

    public long minimumSteps(String s) {
        long ans = 0;
        int l = 0;
        int r = s.length() - 1;
        char[] chararr = s.toCharArray();
        while (l < r) {
            if (chararr[l] == '0')
                l++;
            else {
                if (chararr[r] != '1') {
                    ans += r - l;
                    char temp = chararr[l];
                    chararr[l] = chararr[r];
                    chararr[r] = temp;
                    r--;
                } else
                    r--;

            }
        }
        return ans;
    }

    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((x, y) -> y[1] - x[1]);

        if (a > 0) {
            maxHeap.offer(new int[]{'a', a});
        }
        if (b > 0) {
            maxHeap.offer(new int[]{'b', b});
        }
        if (c > 0) {
            maxHeap.offer(new int[]{'c', c});
        }
        StringBuilder result = new StringBuilder();

        while (!maxHeap.isEmpty()) {
            int[] current = maxHeap.poll();
            int length = result.length();
            if (length >= 2 && result.charAt(length - 1) == current[0] && result.charAt(length - 2) == current[0]) {
                if (maxHeap.isEmpty()) {
                    break;
                }
                int[] next = maxHeap.poll();
                result.append((char) next[0]);
                if (next[1] > 1) {
                    next[1]--;
                    maxHeap.offer(next);
                }
                maxHeap.offer(current);
            } else {
                result.append((char) current[0]);
                if (current[1] > 1) {
                    current[1]--;
                    maxHeap.offer(current);
                }
            }
        }

        return result.toString();
    }

    boolean canweship(int[] nums, int weight, int days) {
        int cur = 0;
        int ans = 1;
        for (int i = 0; i < nums.length; i++) {
            if (cur + nums[i] > weight) {
                ans++;
                cur = nums[i];
            } else {
                cur += nums[i];
            }

            if (ans > days)
                return false;
        }
        return ans <= days;
    }

    public int shipWithinDays(int[] nums, int days) {
        int low = 1;
        int high = 0;
        for (int ele : nums) {
            high += ele;
        }
        int maxi = high;
        int ans = high;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (canweship(nums, mid, days)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public int findKthPositive(int[] arr, int k) {
        int maxi = arr[0];
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            maxi = Math.max(maxi, arr[i]);
            set.add(arr[i]);
        }
        int cur = 0;
        for (int i = 1; i <= maxi; i++) {
            if (!set.contains(i)) {
                cur++;
                if (cur == k)
                    return i;
            }
        }
        return maxi + 1;
    }

    public int maximumSwap(int num) {
        char[] nums = String.valueOf(num).toCharArray();
        int n = nums.length;
        int postfix[] = new int[n];
        postfix[n - 1] = n - 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] > nums[postfix[i + 1]])
                postfix[i] = i;
            else
                postfix[i] = postfix[i + 1];
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] < nums[postfix[i]]) {
                char temp = nums[postfix[i]];
                nums[postfix[i]] = nums[i];
                nums[i] = temp;
                break;
            }
        }
        return Integer.parseInt(new String(nums));
    }

    public boolean rotateString(String s, String goal) {
        int n = s.length();
        if (s.equals(goal))
            return true;
        for (int i = 1; i < n; i++) {
            String one = s.substring(0, i);
            String two = s.substring(i);
            String rotated = two + one;
            if (rotated.equals(goal))
                return true;
        }
        return false;
    }

    public boolean isAnagram(String s, String t) {
        char[] sarr = s.toCharArray();
        char[] tarr = t.toCharArray();
        Arrays.sort(sarr);
        Arrays.sort(tarr);
        return new String(sarr).equals(new String(tarr));
    }

    public long kthLargestLevelSum(TreeNode root, int k) {
        Queue<TreeNode> queue = new LinkedList<>();
        Queue<Long> heap = new PriorityQueue<>(Collections.reverseOrder());
        queue.offer(root);
        while (!queue.isEmpty()) {
            long cursum = 0;
            int n = queue.size();
            for (int i = 0; i < n; i++) {
                TreeNode node = queue.poll();
                System.out.print(node.val + " ");
                cursum += node.val;
                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);
            }
            heap.offer(cursum);
            System.out.println();
        }
        while (k > 0) {
            heap.poll();
            k--;
        }
        return heap.isEmpty() ? -1 : heap.poll();
    }

    public int longestSquareStreak(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for (int ele : nums) {
            long pow = ele * (long) ele;
            if (pow > Integer.MAX_VALUE)
                continue;
            if (Arrays.binarySearch(nums, (int) pow) >= 0) {
                int len = 1;
                while (Arrays.binarySearch(nums, (int) pow) >= 0) {
                    len++;
                    pow = pow * pow;
                    if (pow > Integer.MAX_VALUE)
                        break;

                }
                ans = Math.max(ans, len);
            }
        }
        return ans;
    }

    public String makeFancyString(String s) {
        String ans = "";
        long len = s.length();
        int count = 1;
        char last = '1';
        char[] schar = s.toCharArray();
        int i = 0;
        while (i < s.length()) {
            if (schar[i] == last) {
                count++;
                if (count <= 2) {
                    ans += String.valueOf(schar[i]);
                    i++;
                } else {
                    last = schar[i];
                    while (schar[i] == last) {
                        i++;
                    }
                }
            } else {
                count = 1;
                last = schar[i];
                ans += String.valueOf(schar[i]);
                i++;
            }
        }
        return ans;
    }

    boolean candistribute(int k, int n, int[] quantities) {
        int idx = 0;
        int i = 0;
        int stores = 0;
        for (int prod : quantities) {
            stores += (prod + 1) / k;
        }
        return stores <= n;
    }

    public int minimizedMaximum(int n, int[] quantities) {
        int l = 0;
        int r = Arrays.stream(quantities).max().getAsInt();
        int ans = r;
        while (l < r) {
            int mid = (l + r) / 2;
            if (candistribute(mid, n, quantities)) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

    public int[] decrypt(int[] code, int k) {
        int[] ans = new int[code.length];
        if (k >= 0) {
            for (int i = 0; i < code.length; i++) {
                int sum = 0;
                for (int j = i + 1; j <= i + k; j++) {

                    sum += code[j % (code.length)];
                }
                ans[i] = sum;
            }
            return ans;
        } else {
            for (int i = 0; i < code.length; i++) {
                int sum = 0;
                int idx = i - 1;
                for (int j = 0; j < Math.abs(k); j++) {
                    if (idx < 0)
                        idx = code.length - 1;
                    sum += code[idx--];
                }
                ans[i] = sum;
            }
            return ans;
        }
    }

    int maximumLength(String s) {
        HashMap<String, Integer> mp = new HashMap<>();
        int ans = -1;
        for (int i = 0; i < s.length(); i++) {
            int maxi = 0;
            for (int j = 0; j <= s.length() - (i + 1); j++) {
                String substr = s.substring(j, j + (i + 1));
                if (mp.containsKey(substr)) {
                    mp.put(substr, mp.get(substr) + 1);
                    maxi = Math.max(maxi, mp.get(substr));
                } else {
                    mp.put(substr, 1);
                }
            }
            if (maxi >= 3)
                ans = Math.max(ans, i + 1);
        }
        return ans;
    }

    public int maximumBeauty(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        int ans = 1;
        for (int num : nums) {
            int minus = num - k;
            int plus = num + k;
            for (int i = minus + 1; i < plus; i++) {
                if (mp.containsKey(i)) {
                    mp.put(i, mp.get(i) + 1);
                    ans = Math.max(ans, mp.get(i));
                } else {
                    mp.put(i, 1);
                }
            }

            if (mp.containsKey(num)) {
                mp.put(num, mp.get(num) + 1);
                ans = Math.max(ans, mp.get(num));
            } else {
                mp.put(num, 1);
            }

        }
        return ans;
    }

    public long maximumSubarraySum(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        if (nums.length < k)
            return 0;
        long ans = 0;
        long sum = 0;
        for (int i = 0; i < k; i++) {
            set.add(nums[i]);
            sum += nums[i];
        }
        if (set.size() < k) {
            ans = 0;
        } else {
            ans = sum;
        }

        int start = 0;
        int end = k;
        while (end < nums.length) {
            sum -= nums[start];
            sum += nums[end];
            if (set.contains(nums[start])) {
                set.remove(nums[start]);
            } else {
                set.add(nums[start]);
            }
            if (nums[start + 1] == nums[start])
                set.add(nums[start]);
            set.add(nums[end]);
            if (set.size() == k)
                ans = Math.max(sum, ans);

            start++;
            end++;
        }
        return ans;
    }

    class FindElements {
        TreeNode rootNode;

        public FindElements(TreeNode root) {
            this.rootNode = root;
            Queue<TreeNode> queue = new LinkedList();
            root.val = 0;
            queue.add(root);

            while (!queue.isEmpty()) {
                TreeNode top = queue.poll();
                int val = top.val;
                if (top.left != null) {
                    top.left.val = (2 * val) + 1;
                    queue.add(top.left);
                }

                if (top.right != null) {
                    top.right.val = (2 * val) + 2;
                    queue.add(top.right);
                }
            }
        }

        private boolean isPresent(int target, TreeNode root) {
            if (root == null)
                return false;

            if (root.val == target)
                return true;

            boolean left = false;

            boolean right = false;
            if (root.left != null) {
                left = isPresent(target, root.left);
            }
            if (root.right != null) {
                right = isPresent(target, root.right);
            }
            return left || right;
        }

        public boolean find(int target) {
            return isPresent(target, rootNode);
        }
    }

    public int myAtoi(String s) {
        s = s.strip();
        if (s.isEmpty())
            return 0;

        final int sign = s.charAt(0) == '-' ? -1 : 1;
        if (s.charAt(0) == '+' || s.charAt(0) == '-')
            s = s.substring(1);

        long num = 0;

        for (final char c : s.toCharArray()) {
            if (!Character.isDigit(c))
                break;
            num = num * 10 + (c - '0');
            if (sign * num <= Integer.MIN_VALUE)
                return Integer.MIN_VALUE;
            if (sign * num >= Integer.MAX_VALUE)
                return Integer.MAX_VALUE;
        }

        return sign * (int) num;
    }

    public int numOfSubarrays(int[] arr) {
        final int MOD = 1_000_000_007;
        int even = 0;
        int odd = 0;
        long ans = 0;
        even++;
        if (arr.length == 1) {
            return arr[0] % 2 == 0 ? 0 : 1;
        } else {
            if (arr[0] % 2 == 0) {
                even++;
            } else {
                odd++;
                ans += odd;
            }
        }
        int sum = 0;
        sum += arr[0];
        for (int i = 1; i < arr.length; i++) {
            sum += arr[i];
            if (sum % 2 == 0) {
                ans = (ans + odd) % MOD;
                even++;
            } else {
                ans = (ans + even) % MOD;
                odd++;
            }
        }
        return (int) ans % MOD;

    }

    public int maxAbsoluteSum(int[] nums) {
        int ans = 0;
        int minSum = 0;
        int maxSum = 0;
        for (int num : nums) {
            minSum += num;
            maxSum += num;

            if (maxSum < 0) {
                maxSum = 0;
            }

            if (minSum > 0) {
                minSum = 0;
            }
            ans = Math.max(ans, Math.max(Math.abs(maxSum), Math.abs(minSum)));
        }
        return ans;
    }

    public int lenLongestFibSubseq(int[] arr) {
        int ans = 0;

        HashSet set = new HashSet();
        for (int num : arr) {
            set.add(num);
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int num = arr[i] + arr[j];
                int prev = arr[j];
                int len = 2;
                while (set.contains(num)) {
                    int next = num;
                    num = num + prev;
                    prev = next;
                    len++;
                }
                ans = Math.max(len, ans);
            }
        }
        return ans < 3 ? 0 : ans;
    }

    public int[] applyOperations(int[] nums) {
        int n = nums.length - 1;
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i] = nums[i] * 2;
                nums[i + 1] = 0;
            }
        }
        int l = 0;
        int zc = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[l++] = nums[i];
            } else {
                zc++;
            }
        }
        for (int i = l; i < nums.length; i++) {
            nums[i] = 0;
        }


        return nums;
    }

    public void displayArray(int[] nums) {
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }

    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int l = 0;
        int r = 0;
        int idx = 0;
        int res[][] = new int[nums1.length + nums2.length][2];
        while (l < nums1.length && r < nums2.length) {
            if (nums1[l][0] < nums2[r][0]) {
                res[idx][0] = nums1[l][0];
                res[idx][1] = nums1[l][1];
                idx++;
                l++;
            } else if (nums1[l][0] > nums2[r][0]) {
                res[idx][0] = nums2[r][0];
                res[idx][1] = nums2[r][1];
                idx++;
                r++;
            } else {
                res[idx][0] = nums2[r][0];
                res[idx][1] = nums1[l][1] + nums2[r][1];
                idx++;
                r++;
                l++;
            }

        }
        while (l < nums1.length) {
            res[idx][0] = nums1[l][0];
            res[idx][1] = nums1[l][1];
            idx++;
            l++;
        }

        while (r < nums2.length) {
            res[idx][0] = nums2[r][0];
            res[idx][1] = nums2[r][1];
            idx++;
            r++;
        }
        return Arrays.copyOf(res, idx);
    }

    public int[] pivotArray(int[] nums, int pivot) {
        int less[] = new int[nums.length];
        int greater[] = new int[nums.length];
        int l = 0;
        int g = 0;
        int eq = 0;
        for (int num : nums) {
            if (num < pivot) {
                less[l++] = num;
            } else if (num > pivot) {
                greater[g++] = num;
            } else {
                eq++;
            }
        }
        int i = 0;
        while (i < l) {
            nums[i] = less[i];
            i++;
        }
        while (eq > 0) {
            nums[i++] = pivot;
            eq--;
        }

        int j = 0;
        while (j < g) {
            nums[i++] = greater[j];
            j++;
        }
        return nums;
    }

    class Solution {
        public boolean checkPowersOfThree(int n) {
            while (n > 1) {
                int r = n % 3;
                if (r == 2)
                    return false;
                n /= 3;
            }

            return true;
        }
    }

    public long coloredCells(int n) {
        HashSet<Pair> set = new HashSet<>();
        int ans = 1;

        int dx[] = {0, 0, 1, -1};
        int dy[] = {1, -1, 0, 0};
        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(0, 0));
        set.add(new Pair(0, 0));
        n--;
        while (n > 0) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                Pair cur = queue.poll();
                for (int j = 0; j < 4; j++) {

                    int x = cur.i + dx[j];
                    int y = cur.j + dy[j];
                    if (!set.contains(new Pair(x, y))) {
                        set.add(new Pair(x, y));
                        ans++;
                        queue.offer(new Pair(x, y));
                    }
                }
            }
            n--;
        }
        return ans;
    }

    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int ans1 = 0, ans2 = 0;
        int n = grid.length;
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (!set.contains(grid[i][j])) set.add(grid[i][j]);
                else ans1 = grid[i][j];
            }
        }
        for (int i = 1; i <= n * n; i++) {
            if (!set.contains(i)) {
                ans2 = i;
                break;
            }
        }
        return new int[]{ans1, ans2};
    }

    int minCapAns = Integer.MAX_VALUE;

    public void dpMinCap(int[] nums, int k, int ele, int idx) {
        if (idx < 0 || k == 0) {
            if (0 == k) {
                minCapAns = Math.min(ele, minCapAns);
            }
            return;
        }
        dpMinCap(nums, k, ele, idx - 1);
        ele = Math.max(ele, nums[idx]);
        dpMinCap(nums, k - 1, ele, idx - 2);
    }

    public int minCapability(int[] nums, int k) {
        dpMinCap(nums, k, Integer.MIN_VALUE, nums.length - 1);
        return minCapAns;
    }

    public boolean divideArray(int[] nums) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int num : nums) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry entry : mp.entrySet()) {

            if ((int) (entry.getValue()) % 2 != 0) {
                return false;
            }
        }
        return true;
    }

    public int minimumRecolors(String s, int k) {
        int ans = Integer.MAX_VALUE;
        int curBlack = 0;
        int maxb = 0;
        for (int i = 0; i < k; i++) {
            if (s.charAt(i) == 'B') curBlack++;
        }
        int left = 1;
        int right = k;
        while (right < s.length()) {
            if (s.charAt(left - 1) == 'B') curBlack--;
            if (s.charAt(right) == 'B') curBlack++;

            ans = Math.min(ans, k - curBlack);

            left++;
            right++;
        }

        return Math.max(ans, 0);
    }

    public boolean validPalindrome(String s) {
        for (int left = 0, right = s.length() - 1; left < right; ++left, --right) {
            if (s.charAt(left) != s.charAt(right)) {
                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
        }
        return true;
    }

    private boolean isPalindrome(String s, int startIndex, int endIndex) {
        for (int i = startIndex, j = endIndex; i < j; ++i, --j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
        }
        return true;
    }

    public int maxHeight(TreeNode root) {
        if (root == null) return 0;
        return 1 + maxHeight(root.left);
    }

    public int computeHeight(TreeNode root) {
        int height = 0;
        while (root.left != null) {
            height++;
            root = root.left;
        }
        return height;
    }

    public boolean nodeExists(TreeNode root, int index, int height) {
        int left = 0, right = (1 << height) - 1; // Range [0, 2^h - 1]
        int mid;

        for (int i = 0; i < height; i++) {
            mid = left + (right - left) / 2;
            if (index <= mid) {
                root = root.left;
                right = mid;
            } else {
                root = root.right;
                left = mid + 1;
            }
        }
        return root != null;
    }

    // Function to count nodes in a complete binary tree
    public int countNodes(TreeNode root) {
        if (root == null) return 0;

        int height = 0;


        TreeNode temproot = root;
        int left = 0;
        int leftmostind = 0;
        while (temproot != null) {
            height++;
            leftmostind--;
            temproot = temproot.left;
        }

        return (1 << height) - 1 + left;
    }

    public static TreeNode constructCompleteBinaryTree(Integer[] values) {
        if (values == null || values.length == 0 || values[0] == null)
            return null;

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int index = 1;

        while (index < values.length) {
            TreeNode current = queue.poll();

            // Add left child
            if (index < values.length && values[index] != null) {
                current.left = new TreeNode(values[index]);
                queue.offer(current.left);
            }
            index++;

            // Add right child
            if (index < values.length && values[index] != null) {
                current.right = new TreeNode(values[index]);
                queue.offer(current.right);
            }
            index++;
        }

        return root;
    }

    public void printLevelOrder(TreeNode root) {
        if (root == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.print(node.val + " ");
            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
    }


    public int maxContainers(int n, int w, int maxWeight) {
        double cells = Math.pow(n, 2.0);
        double max = cells * w;

        if (max <= maxWeight) return (int) cells;
        else return maxWeight / w;
    }

    public int countDays(int days, int[][] meetings) {
        List<List<Integer>> list = new ArrayList<>();
        int countdays = 0;
        Arrays.sort(meetings, Comparator.comparingInt(arr -> arr[0]));
        for (int i = 0; i < meetings.length; ) {
            int start = meetings[i][0];
            int end = meetings[i][1];
            while (i + 1 < meetings.length && meetings[i + 1][0] <= end) {
                end = Math.max(meetings[i + 1][1], end);
                i++;
            }
            countdays += (end - start) + 1;
            i++;
        }
        return days - countdays;
    }

    public boolean hasSameDigits(String s) {
        String temp = new String(s);
        while (temp.length() > 2) {
            StringBuilder cur = new StringBuilder();
            for (int i = 0; i < temp.length() - 1; i++) {
                int one = Integer.parseInt(temp.substring(i, i + 1));
                int two = Integer.parseInt(temp.substring(i + 1, i + 2));
                int o = (one + two) % 10;
                cur.append(o);
            }
            temp = cur.toString();
        }

        return temp.charAt(0) == temp.charAt(1);
    }

    public boolean hasSpecialSubstring(String s, int k) {
        for (int i = 0; i <= (s.length() - k); i++) {
            String one = s.substring(i, i + k);
            if (i > 0) {
                if (s.charAt(i - 1) == s.charAt(i)) continue;
            }
            if (i + k < s.length())
                if (one.charAt(k - 1) == s.charAt(i + k)) continue;
            boolean breaked = true;
            for (int j = 0; j + 1 < k; j++) {
                if (one.charAt(j) != one.charAt(j + 1)) {
                    breaked = false;
                    break;
                }
            }
            if (breaked) return true;
        }
        return false;
    }

    public boolean validMountainArray(int[] arr) {
        if (arr.length == 1) return true;
        for (int i = 0; i + 1 < arr.length; i++) {
            if (arr[i] == arr[i + 1]) return false;
            if (arr[i] > arr[i + 1]) return isStrictlyDecreaing(arr, i);
        }

        return false;
    }

    private boolean isStrictlyDecreaing(int[] arr, int i) {
        if (i == arr.length - 1) return false;
        i++;
        for (; i + 1 < arr.length; i++) {
            if (arr[i] < arr[i + 1])
                return false;
            if (arr[i] == arr[i + 1]) return false;
        }
        return true;
    }

    public int[][] sortMatrix(int[][] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        List<List<Integer>> lowerTriangle = new ArrayList<>();
        List<List<Integer>> upperTriangle = new ArrayList<>();

        int row = 1;
        int col = 0;
        while (col < n) {
            int i = col;
            int j = 0;
            List<Integer> diag = new ArrayList<>();
            while (j < n && i < n) {
                System.out.println(arr[i][j]);
                diag.add(arr[i][j]);
                i++;
                j++;
            }
            lowerTriangle.add(diag);
            col++;
        }

        while (row < n) {
            int i = 0;
            int j = row;
            List<Integer> diag = new ArrayList<>();
            while (j < n && i < n) {
                System.out.println(arr[i][j]);
                diag.add(arr[i][j]);
                i++;
                j++;
            }
            upperTriangle.add(diag);
            row++;
        }
        for (List<Integer> row1 : upperTriangle) {
            Collections.sort(row1);
        }
        for (List<Integer> row1 : lowerTriangle) {
            Collections.sort(row1, Collections.reverseOrder());
        }


        row = 1;
        col = 0;
        while (col < n) {
            int i = col;
            int j = 0;
            while (j < n && i < n) {
                arr[i][j] = lowerTriangle.get(col).get(j);
                i++;
                j++;
            }
            col++;
        }

        while (row < n) {
            int i = 0;
            int j = row;
            int temp = 0;
            while (j < n && i < n) {
                arr[i][j] = upperTriangle.get(row - 1).get(temp++);
                i++;
                j++;
            }
            row++;
        }


        return arr;
    }

    public int numJewelsInStones(String jewels, String stones) {
        int ans = 0;
        for (char ch : stones.toCharArray()) {
            if (jewels.contains(String.valueOf(ch))) {
                ans++;
            }
        }
        return ans;
    }

    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] > 0 || k == 0)
                break;
            nums[i] = -nums[i];
            --k;
        }

        return Arrays.stream(nums).sum() - (k % 2) * Arrays.stream(nums).min().getAsInt() * 2;
    }

    public int buttonWithLongestTime(int[][] events) {
        if (events.length == 1) return 0;
        int ans = 0;
        int time = events[0][1];
        for (int i = 1; i < events.length; i++) {
            int curTime = events[i][1] - events[i - 1][1];
            if (curTime > time) {
                time = curTime;
                ans = events[i][0];
            }
        }
        return ans;
    }

    public int minimumMoves(String s) {
        int l = 0;
        int r = 2;
        int ans = 0;
        while (l < s.length()) {
            if (s.charAt(l) == 'X') {
                ans++;
                l += 3;
            } else {
                l++;
            }
        }
        return ans;
    }


    public int maxGoodNumber(int[] nums) {


        Integer[] numsBoxed = Arrays.stream(nums).boxed().toArray(Integer[]::new);

        Arrays.sort(numsBoxed, (a, b) -> {
            int diff = Integer.bitCount(b) - Integer.bitCount(a);
            return diff == 0 ? Integer.compare(b, a) : diff;
        });
        String ans = "";
        for (int num : numsBoxed) {
            ans += Integer.toBinaryString(num);
        }
        return Integer.parseInt(ans);
    }

    List<int[]> buildAndMergeOpen(int[][] rectangles, boolean vertical) {
        List<int[]> intervals = new ArrayList<>();
        for (int[] rect : rectangles) {
            intervals.add(vertical ? new int[]{rect[0], rect[2]} : new int[]{rect[1], rect[3]});
        }

        intervals.sort(Comparator.comparingInt(a -> a[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = intervals.get(0);
        for (int i = 1; i < intervals.size(); i++) {
            int[] next = intervals.get(i);
            if (current[1] > next[0]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                merged.add(current);
                current = next;
            }
        }

        merged.add(current);
        return merged;
    }

    public boolean checkValidCuts(int n, int[][] rectangles) {
        List<int[]> mergedX = buildAndMergeOpen(rectangles, true);
        if (mergedX.size() >= 3) {
            return true;
        }

        List<int[]> mergedY = buildAndMergeOpen(rectangles, false);
        if (mergedY.size() >= 3) {
            return true;
        }

        return false;
    }


    //    public List<Integer> partitionLabels(String s) {
//        Map<Character, List<Integer>> mp = new HashMap<>();
//        List<Integer> ans = new ArrayList<>();
//
//        for (int i = 0; i < s.length(); i++) {
//            if (!mp.containsKey(s.charAt(i))) {
//                List<Integer> temp = new ArrayList<>();
//                temp.add(i);
//                int lastidx = i;
//                for (int j = i; j < s.length(); j++) {
//                    if (s.charAt(j) == s.charAt(i)) lastidx = j;
//                }
//                temp.add(lastidx);
//                mp.put(s.charAt(i), temp);
//            }
//        }
//        List<List<Integer>> intervals = new ArrayList<>();
//        for (Map.Entry<Character, List<Integer>> entry : mp.entrySet()) {
//            intervals.add(entry.getValue());
//        }
//
//        intervals.sort(Comparator.comparingInt(l -> l.get(0)));
//
//
//        List<Integer> cur = intervals.get(0);
//        int ans1 = 0;
//        for (int i = 1; i < intervals.size(); i++) {
//            List<Integer> next = intervals.get(i);
//            if (cur.get(1) > next.get(0)) {
//                cur.set(1, Math.max(cur.get(1), next.get(1)));
//            } else {
//                ans.add((cur.get(1) - cur.get(0)) + 1);
//                ans1 += (cur.get(1) - cur.get(0)) + 1;
//                cur = next;
//            }
//        }
//        ans.add(s.length() - ans1);
//        return ans;
//    }
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                ans.add(end - start + 1);
                start = i + 1;
            }
        }
        return ans;
    }

    public List<Integer> partitionLabels1(String s) {
        Map<Character, Integer> last = new HashMap<>(); // Stores last occurrence of each character
        List<Integer> ans = new ArrayList<>();

        // Step 1: Find the last occurrence of each character
        for (int i = 0; i < s.length(); i++) {
            last.put(s.charAt(i), i);
        }

        // Step 2: Traverse and partition
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last.get(s.charAt(i))); // Expand the segment
            if (i == end) { // If we reach the segment end, finalize partition
                ans.add(end - start + 1);
                start = i + 1;
            }
        }
        return ans;
    }

    public void recursive(TreeNode root) {
        if (root.right == null && root.left == null) {
            System.out.println(root.val);
        }
        recursive(root.right);
        recursive(root.left);
    }

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        recursive(root);
        return root;
    }

    public boolean isSorted(List<Integer> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    public int minimumPairRemoval(int[] nums) {
        int n = nums.length;
        if (n == 1) return 0;
        int ans = 0;
        List<Integer> list = Arrays.stream(nums).boxed().toList();
        while (!isSorted(list)) {
            list = transform(list);
            ans++;
        }
        return ans;
    }

    private List<Integer> transform(List<Integer> list) {
        int mini = list.stream().min(Comparator.naturalOrder()).get().intValue();
        List<Integer> ans = new ArrayList<>();
        boolean done = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == mini && !done) {
                if (i == list.size() - 1) {
                    ans.remove(ans.size() - 1);
                    ans.add(list.get(i - 1) + list.get(i));
                    return ans;
                } else {
                    ans.add(list.get(i) + list.get(i + 1));
                    i++;
                    continue;
                }
            }
            ans.add(list.get(i));
        }
        return ans;
    }

    public long countGood(int[] nums, int k) {
        Map<Integer, Integer> frequencyCounter = new HashMap<>();
        long totalCount = 0;
        long currentSize = 0;
        int startIndex = 0;

        for (int num : nums) {
            currentSize += frequencyCounter.getOrDefault(num, 0);
            frequencyCounter.merge(num, 1, Integer::sum);

            while (currentSize - frequencyCounter.get(nums[startIndex]) + 1 >= k) {
                currentSize -= frequencyCounter.merge(nums[startIndex], -1, Integer::sum);
                startIndex++;
            }

            if (currentSize >= k) {
                totalCount += startIndex + 1;
            }
        }

        return totalCount;
    }

    public int numEquivDominoPairs(int[][] dominoes) {
        int n = dominoes.length;
        int ans = 0;
        HashMap<String, Integer> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            if (dominoes[i][0] > dominoes[i][1]) {
                int temp = dominoes[i][0];
                dominoes[i][0] = dominoes[i][1];
                dominoes[i][1] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            String s = String.valueOf(dominoes[i][0]) + String.valueOf(dominoes[i][1]);
            mp.put(s, mp.getOrDefault(s, 0) + 1);

        }
        for (Map.Entry<String, Integer> entry : mp.entrySet()) {
            if (entry.getValue() > 1) {
                ans += entry.getValue();
            }
        }
        return ans;
    }

    public String pushDominoes(String dominoes) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < dominoes.length(); i++) {
            if (dominoes.charAt(i) == 'L') {
                queue.add(i);
            } else if (dominoes.charAt(i) == 'R') {
                queue.add(i);
            }
        }
        char[] chars = dominoes.toCharArray();
        while (!queue.isEmpty()) {
            int index = queue.poll();
            if (chars[index] == 'L' && index - 1 >= 0 && chars[index - 1] == '.') {
                chars[index - 1] = 'L';
                queue.add(index - 1);
            } else if (chars[index] == 'R') {
                if (index + 1 < chars.length && chars[index + 1] == '.') {
                    if (index + 2 < chars.length && chars[index + 2] == 'L') {
                        queue.poll();
                    } else {
                        chars[index + 1] = 'R';
                        queue.add(index + 1);
                    }
                }
            }
        }
        return String.valueOf(chars);
    }

    public int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
        Map<Integer, Integer> frequencyCounter = new HashMap<>();
        for (int num : nums) {
            frequencyCounter.put(num, frequencyCounter.getOrDefault(num, 0) + 1);
        }

        Queue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
        for (Map.Entry<Integer, Integer> entry : frequencyCounter.entrySet()) {
            queue.add(entry);
        }

        for (int i = 0; i < k; i++) {
            ans[i] = queue.poll().getKey();
        }

        return ans;
    }

    static class MedianFinder {
        Queue<Integer> maxHeap;
        Queue<Integer> minHeap;

        public MedianFinder() {
            minHeap = new PriorityQueue<>();
            maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        }

        public void addNum(int num) {
            if (maxHeap.isEmpty() || num <= maxHeap.peek())
                maxHeap.offer(num);
            else
                minHeap.offer(num);

            if (maxHeap.size() < minHeap.size())
                maxHeap.offer(minHeap.poll());
            else if (maxHeap.size() - minHeap.size() > 1)
                minHeap.offer(maxHeap.poll());
        }

        public double findMedian() {
            if (maxHeap.size() == minHeap.size())
                return (double) (maxHeap.peek() + minHeap.peek()) / 2.0;
            return (double) maxHeap.peek();
        }
    }

    public ListNode mergeNodes(ListNode head) {
        ListNode ans = null;
        ListNode temp = ans;
        List<Integer> list = new ArrayList<>();
        int cur = 0;
        while (head != null) {
            if (head == null) break;
            if (head.val == 0) {
                cur += head.val;
                list.add(cur);
                cur = 0;
            } else {
                cur += head.val;
            }
            head = head.next;
            System.out.println("Cur: " + cur);
        }
        for (int num : list) {
            if (num != 0) {
                ListNode newNode = new ListNode(num);
                temp.next = newNode;
                temp = temp.next;
            }
        }
        return ans;
    }


    public int numberOfBeams(String[] bank) {
        int previousCount = 0;
        int totalBeams = 0;

        for (String row : bank) {
            int currentCount = 0;
            char[] devices = row.toCharArray();
            for (char device : devices) {
                if (device == '1') {
                    ++currentCount;
                }
            }
            if (currentCount > 0) {
                totalBeams += previousCount * currentCount;
                previousCount = currentCount;
            }
        }
        return totalBeams;
    }

    class PairTree {
        TreeNode node;
        Integer val;

        PairTree(TreeNode node, Integer val) {
            this.node = node;
            this.val = val;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Queue<PairTree> queue = new LinkedList<>();
        Map<Integer, List<Integer>> map = new TreeMap<>();
        queue.add(new PairTree(root, 0));
        while (!queue.isEmpty()) {
            for (int i = 0; i < queue.size(); i++) {
                PairTree pair = queue.poll();
                if (pair.node.left != null) {
                    queue.add(new PairTree(pair.node.left, pair.val - 1));
                }
                if (pair.node.right != null) {
                    queue.add(new PairTree(pair.node.right, pair.val + 1));
                }
                List<Integer> list = map.getOrDefault(pair.val, new ArrayList<>());
                list.add(pair.node.val);
                map.put(pair.val, list);
            }
        }
        List<List<Integer>> res = new ArrayList<>();

        for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
            Collections.sort(entry.getValue());
            res.add(entry.getValue());
        }
        return res;
    }


    public boolean isPowerOfTwo1(int n) {
        BigDecimal arr[] = new BigDecimal[33];
        for (int i = 0; i < 33; i++) {
//            if (i > 31) {
            int nn = i;
            if (nn == 0) {
                arr[i] = new BigDecimal(1);
                continue;
            }
            BigDecimal b = new BigDecimal(2);
            while (nn > 1) {
                if (n % 2 == 0) {
                    b = b.multiply(b);
                    nn = nn / 2;
                } else {
                    b = b.multiply(new BigDecimal(2));
                    nn--;
                }
            }
            arr[i] = b;
        }
//        else
//                arr[i] = new BigDecimal(Math.pow(2, i));

        System.out.println(Math.pow(2, 32));
        BigDecimal num = new BigDecimal(n);
        for (int i = 0; i <= 32; i++) {
            if (arr[i].compareTo(num) == 0) {
                return true;
            }
        }
        return false;
    }

    public void pow(int x, int n) {
        int res = 1;
        int tempn = n;
        int tempx = x;
        if (n < 0) {
            res = 1;
        } else {
            while (n > 0) {
                if (n % 2 == 0) {
                    x = x * x;
                    n = n / 2;
                } else {
                    res = res * x;
                    n--;
                }
            }
        }
        System.out.println("Iterative " + res);
        System.out.println("Inbuilt " + Math.pow(tempx, tempn));
    }

    public boolean isPowerOfTwo(int n) {
        BigInteger bigInteger[] = new BigInteger[33];
        bigInteger[0] = new BigInteger("1");
        BigInteger two = new BigInteger("2");
        for (int i = 1; i < 33; i++) {
            BigInteger b = two.multiply(bigInteger[i - 1]);
            bigInteger[i] = new BigInteger(b.toString());
        }

        for (int i = 0; i < bigInteger.length; i++) {
            if (bigInteger[i].compareTo(new BigInteger(String.valueOf(n))) == 0) {
                return true;
            }
        }


        return Arrays.stream(bigInteger).anyMatch(b -> b.compareTo(new BigInteger(String.valueOf(n))) == 0);
    }

    public void reorderList(ListNode head) {
        Map<ListNode, ListNode> mp = new HashMap<>();
        ListNode prev = null;
        ListNode temp = head;

        while (temp != null) {
            mp.put(temp, prev);
            prev = temp;
            temp = temp.next;
        }
        ListNode last = prev;

        temp = head;
        while (temp != last && temp.next != last && last != null) {
            ListNode next = temp.next;
            ListNode nextLast = mp.get(last);
            temp.next = last;
            last.next = next;
            temp = next;
            last = nextLast;
        }
        System.out.println("lslkdjflsjdf");
    }

    public ListNode constructList(int arr[]) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        ListNode head = new ListNode(arr[0]);
        ListNode current = head;

        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }

        return head;
    }

    class Node {
        public int key;
        public int value;

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    class LRUCache {
        public LRUCache(int capacity) {
            this.capacity = capacity;
        }

        public int get(int key) {
            if (!keyToNode.containsKey(key))
                return -1;

            Node node = keyToNode.get(key);
            cache.remove(node);
            cache.add(node);
            return node.value;
        }

        public void put(int key, int value) {
            if (keyToNode.containsKey(key)) {
                keyToNode.get(key).value = value;
                get(key);
                return;
            }

            if (cache.size() == capacity) {
                Node lastNode = cache.iterator().next();
                cache.remove(lastNode);
                keyToNode.remove(lastNode.key);
            }

            Node node = new Node(key, value);
            cache.add(node);
            keyToNode.put(key, node);
        }

        private int capacity;
        private Set<Node> cache = new LinkedHashSet<>();
        private Map<Integer, Node> keyToNode = new HashMap<>();
    }

    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r = 0;
        Map<Character, Integer> map = new HashMap<>();
        if (s.isEmpty()) return 0;
        int ans = 1;
        boolean noDuplicate = true;
        for (int i = 0; i < s.length(); i++) {
            char cur = s.charAt(i);
            if (map.containsKey(cur)) {
                ans = Math.max(ans, (r - l) + 1);
                l = map.get(cur) + 1;
                r = i;
                map.put(cur, i);

                int finalL = l;
                map = map.entrySet().stream().filter((a) -> a.getValue() >= finalL).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
                noDuplicate = false;
            } else {
                map.put(cur, i);
                r = i;
                ans = Math.max(ans, (r - l) + 1);
            }
        }
        if (noDuplicate) {
            return map.size();
        }
        return ans;
    }

    public void streamLearning() {
        Map<Integer, List<String>> byLength = Stream.of("cat", "dog", "lion", "tiger")
                .collect(Collectors.groupingBy(String::length));
        System.out.println(byLength);
    }

    public boolean reorderedPowerOf2(int n) {
        List<BigInteger> bigInteger = new ArrayList<>();
        String sortedN;
        char[] nchar = String.valueOf(n).toCharArray();
        Arrays.sort(nchar);
        sortedN = new String(nchar);
//
//        List<String> strings = new ArrayList<>();
//        bigInteger.add(new BigInteger("1"));
//        BigInteger two = new BigInteger("2");
//        BigInteger tenPower9 = new BigInteger("10000000001");
//        for (int i = 1; bigInteger.getLast().compareTo(tenPower9) < 0; i++) {
//            BigInteger b = two.multiply(bigInteger.getLast());
//            bigInteger.add(new BigInteger(b.toString()));
//        }
//        strings = bigInteger.stream().map(bigint -> {
//            char[] s = bigint.toString().toCharArray();
//            Arrays.sort(s);
//            return new String(s);
//        }).toList();

        String[] strings = {"1", "2", "4", "8", "16", "23", "46", "128", "256", "125", "0124", "0248", "0469", "1289", "13468", "23678", "35566", "011237", "122446", "224588", "0145678", "0122579", "0134449", "0368888", "11266777", "23334455", "01466788", "112234778", "234455668", "012356789", "0112344778", "1234446788", "2244667999", "2345588999", "11146778899"};
        return Arrays.asList(strings).contains(sortedN);
    }

    public static void main(String[] args) {


        CP cp = new CP();
        cp.temp();
        int[] nums = {1, 2, 3, 4, 5};

        int[][] twod = {{1, 2}, {2, 1}, {3, 4}, {5, 6}};
        int[][] twod1 = {{1, 3}, {2, 2}};
        int[][] twod2 = {{1, 4}, {3, 2}, {4, 1}};
        String s1 = "tmmzuxt";
        String s2 = "";
        int k = 10;
        System.out.println(cp.reorderedPowerOf2(45));
//        cp.streamLearning();

//        ListNode head = cp.constructList(nums);
//        cp.reorderList(head);
//        cp.pow(2, 3);
//        System.out.println(cp.isPowerOfTwo(2147483647));


//        TreeNode root = cp.constructCompleteBinaryTree(new Integer[]{1, 2, 3, 4, 6, 5, 7});
//
//        System.out.println(cp.verticalTraversal(root));

        // System.out.println(cp.largestNumber(nums));
        // String[] strings = {"leet", "code", "leetcode"};
        // System.out.println(cp.longestCommonPrefix(strings));
        // System.out.println(cp.minExtraChar("leetscode", strings));
        // int []arr1={1,10,100};
        // int []arr2={1000};
        // String[]starr1={"01:15","02:00"};
        // String[]starr2={"02:00","03:00"};
        // System.out.println(cp.haveConflict(starr1,starr2));
        // MyCalendarTwo1 mcal = new MyCalendarTwo1();
        // int[][] mat = {{10, 20}, {50, 60}, {10, 40}, {5, 15}, {5, 10}, {25, 55}};
        // for (int i = 0; i < mat.length; i++) {
        // System.out.println(mcal.book(mat[i][0], mat[i][1]));
        // }
        // System.out.println(cp.minSubarray(nums, 3));

        // System.out.println(cp.checkInclusion(s1, s2));
        // System.out.println(cp.areSentencesSimilar(s1, s2));
        // System.out.println(cp.minLength(s1));
        // System.out.println(cp.minSwaps(s1));
        // System.out.println(cp.removeDuplicates(nums));
        // cp.rotate(nums, 3);
        // cp.moveZeroes(nums);
        // System.out.println(cp.missingNumber(nums));
        // System.out.println(cp.maxWidthRamp(nums));
        // cp.twoSum(nums, 6);
        // cp.rearrangeArray(nums);
        // System.out.println(cp.smallestChair(twod, 6));
        // System.out.println(cp.minGroups(twod));
        // System.out.println(cp.minEatingSpeed(nums, 8));
        // System.out.println(cp.minDays(nums, 3, 1));
        // System.out.println(cp.smallestDivisor(nums, 1000000));
        // System.out.println(cp.removeOuterParentheses(s1));
        // System.out.println(cp.minimumSteps(s1));
        // System.out.println(cp.shipWithinDays(nums, 1));
        // System.out.println(cp.maximumSwap(98368));
        // System.out.println(cp.rotateString(s1, s2));
        // System.out.println(cp.makeFancyString(s1));
        // cp.decrypt(nums, 3);
        // System.out.println(cp.maximumSubarraySum(nums, 2));
        // System.out.println(cp.maximumLength(s1));
//        System.out.println(cp.maximumBeauty(nums, k));
//        System.out.println(cp.myAtoi(s1));
//        System.out.println(cp.numOfSubarrays(nums));
//        System.out.println(cp.maxAbsoluteSum(nums));
//        cp.displayArray(cp.applyOperations(nums));
//        int res[][] = cp.mergeArrays(twod1, twod2);
//        System.out.println();
//        System.out.println(cp.pivotArray(nums, 10));
//        System.out.println(cp.checkPowersOfThree(12));
//        System.out.println(cp.coloredCells(3));
//        int[] missingAndRepeatedValues = cp.findMissingAndRepeatedValues(twod1);
//        System.out.println(missingAndRepeatedValues[0]);
//        System.out.println(missingAndRepeatedValues[1]);
//        System.out.println(cp.minCapability(nums, 2));
//        System.out.println(cp.divideArray(nums));
//        System.out.println(cp.minimumRecolors(s1, 2));

//        System.out.println(cp.validPalindrome(s1));
//        TreeNode root = cp.constructCompleteBinaryTree(nums);
//        System.out.println(cp.countNodes(root));
//        System.out.println(cp.maxContainers(3, 5, 20));
//        System.out.println(cp.countDays(57, twod));
//        System.out.println(cp.hasSameDigits(s1));
//        System.out.println(cp.hasSpecialSubstring(s1, 2));
//        System.out.println(cp.validMountainArray(nums));
//        System.out.println(cp.sortMatrix(twod));
//        System.out.println(cp.minimumMoves(s1));
//        System.out.println(cp.partitionLabels(s1));
//        System.out.println(cp.minimumPairRemoval(nums));

//        Router router = new Router(5); // Initialize Router with memoryLimit of 3.
//        System.out.println(router.addPacket(4, 2, 1));
//        System.out.println(router.getCount(2, 1, 1));
//        router.forwardPacket();
//        System.out.println(router.getCount(2, 1, 1));
//        System.out.println(router.addPacket(4, 2, 1));
//        System.out.println(router.getCount(2, 1, 1));

//        System.out.println(cp.countGood(nums, 2));
//        System.out.println(cp.numEquivDominoPairs(twod));
//        System.out.println(cp.pushDominoes(s1));

//        MedianFinder medianFinder = new MedianFinder();
//        medianFinder.addNum(1);    // arr = [1]
//        medianFinder.addNum(2);    // arr = [1, 2]
//        medianFinder.findMedian(); // return 1.5 (i.e., (1 + 2) / 2)
//        medianFinder.addNum(3);    // arr[1, 2, 3]
//        medianFinder.findMedian(); // return 2.0
    }

}
