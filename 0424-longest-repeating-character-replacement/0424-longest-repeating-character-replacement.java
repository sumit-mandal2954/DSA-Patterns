class Solution {
    public int MaxLength(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        int r = 0;
        int l = 0;
        int maxLen = 0;
        int count = 0;
        int ans = Integer.MIN_VALUE;
        int maxfre = 0;
        while (r < s.length()) {
            if (map.containsKey(s.charAt(r))) {
                map.put(s.charAt(r), map.get(s.charAt(r)) + 1);

            } else {
                map.put(s.charAt(r), 1);
            }
            maxfre = Math.max(maxfre, map.get(s.charAt(r)));
            count = (r - l + 1) - maxfre;
            while (count > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                for (var key : map.keySet()) {
                    maxfre = Math.max(maxfre, map.get(key));
                }
                if (map.get(s.charAt(l)) == 0) {
                    map.remove(s.charAt(l));
                }
                l++;
                count = (r - l + 1) - maxfre;
            }

            ans = Math.max(ans, r - l + 1);
            r++;
        }
        return ans;
    }

    public int longestKSubstr(String s, int k) {
        return MaxLength(s, k);
    }

    public int characterReplacement(String s, int k) {
        return longestKSubstr(s, k);
    }
}