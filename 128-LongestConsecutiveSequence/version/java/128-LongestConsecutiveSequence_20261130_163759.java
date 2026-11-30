// Last updated: 30/11/2026, 16:37:59
// OPTIMAL : Hashset
1class Solution {
2    public int longestConsecutive(int[] nums) {
3       if (nums.length == 0) return 0;
4        Set<Integer> set = new HashSet<>();
5        for (int num : nums) {
6            set.add(num);
7        }
8        int max = 0;
9        for (int num : set) {
10            if (!set.contains(num - 1)) {
11                int curr = num;
12                int count = 1;
13
14                while (set.contains(curr + 1)) {
15                    curr++;
16                    count++;
17                }
18                max = Math.max(max, count);
19            }
20        }
21        return max;
22    }
23}