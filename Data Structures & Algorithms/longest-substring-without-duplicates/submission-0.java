class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        char[] arr = s.toCharArray();
        int n = arr.length;

        Set<Character> set = new HashSet();
        int start, end, maxLen;
        start = end = maxLen = 0;

        while (end < n) {

            if (set.contains(arr[end])){

                maxLen = Math.max(maxLen, set.size());

                while (set.contains(arr[end])) {
                    
                    set.remove(arr[start]);
                    start++;

                }
                
            }

            set.add(arr[end]);
            end++;
        }

        maxLen = Math.max(maxLen, set.size());

        return maxLen;
    }
}
