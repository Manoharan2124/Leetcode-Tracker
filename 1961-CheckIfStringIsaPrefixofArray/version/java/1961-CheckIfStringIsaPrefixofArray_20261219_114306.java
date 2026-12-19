// Last updated: 12/19/2026, 11:43:06 AM
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        int i = 0;
4        for (String word : words) {
5            if (!s.startsWith(word, i))
6                return false;
7            i += word.length();
8            if (i == s.length())
9                return true;
10        }
11
12        return false;
13    }
14}