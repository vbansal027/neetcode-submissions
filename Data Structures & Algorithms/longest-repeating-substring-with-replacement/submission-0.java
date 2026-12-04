class Solution {


    public int characterReplacement(String s, int k) {
        
        char[] arr = s.toCharArray();

        Map<Character, Integer> count = new HashMap();
        int l, r, maxf, ans;
        l = r = maxf = ans = 0;

        while (r < arr.length) {

            count.put(arr[r], count.getOrDefault(arr[r], 0) + 1);
            maxf = Math.max(maxf, count.get(arr[r]));

            while ((r-l+1) - maxf > k) {
                count.put(arr[l], count.get(arr[l]) - 1);
                l++;
            }

            ans = Math.max(ans, r-l+1);
            r++;
        }

        return ans;
    }
}
