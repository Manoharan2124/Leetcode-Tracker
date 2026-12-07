// Last updated: 12/7/2026, 11:03:26 AM
1class Solution {
2    public int minimumBuckets(String hamsters) {
3        if (("H" + hamsters + "H").contains("HHH"))
4            return -1;
5        int n = hamsters.length();
6        int count = n - hamsters.replace("H", "").length();
7        int pairs = (n - hamsters.replace("H.H", "").length()) / 3;
8        return count - pairs;
9    }
10}