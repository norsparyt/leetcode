// Last updated: 30/11/2026, 16:21:51
// HashMap Soln : O(n) and O(n)
1class Solution {
2    public int longestConsecutive(int[] nums) {
3        //create hashmap of elements with t/f
4        //check both sides of each ith element 
5        //and start loop if present in map and false
6        int n = nums.length;
7        Map<Integer, Boolean> map = new HashMap<>();
8        for(int i = 0; i < n; i++){
9            map.put(nums[i], false);
10        }
11        int max = 0;
12        for(int i = 0; i < n; i++){
13            int count = 1;
14            int curr = nums[i] + 1;
15            while(map.containsKey(curr) && !map.get(curr)){
16                map.put(curr, true); 
17                curr++;
18                count++;
19                }
20            curr = nums[i]-1;
21            while(map.containsKey(curr) && !map.get(curr)){
22                map.put(curr, true);
23                curr--; 
24                count++;
25                }
26            max = Math.max(max, count);
27            }
28        return max;
29    }
30}