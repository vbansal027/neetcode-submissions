class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int k = s1.length();
        int n = s2.length();

        if (k>n) return false;

        // fixed window of size k

        Map<Character, Integer> fMapS1 = new HashMap<>();

        for (char c : s1.toCharArray()) {
            fMapS1.put(c, fMapS1.getOrDefault(c, 0) + 1);
        }

        int l = 0;
        int r = l+k-1;

        Map<Character, Integer> fMapWindow = new HashMap();
        for (int i=l; i<=r; i++) {
            fMapWindow.put(s2.charAt(i), fMapWindow.getOrDefault(s2.charAt(i), 0) + 1);
        }

        while ((r < n) && (!fMapS1.equals(fMapWindow))) {
            fMapWindow.put(s2.charAt(l), fMapWindow.get(s2.charAt(l)) - 1);
            if (fMapWindow.get(s2.charAt(l)) == 0) {
                fMapWindow.remove(s2.charAt(l));
            }
            l++;
            r++;
            if (r<n) {
                fMapWindow.put(s2.charAt(r), fMapWindow.getOrDefault(s2.charAt(r), 0) + 1);
            }
        }

        return (r < n);
    }
}
