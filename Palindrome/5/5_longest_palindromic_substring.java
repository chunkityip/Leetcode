class Solution {
    public String longestPalindrome(String s) {
        String res = "";
        for (int i = 0; i < s.length(); i++) {
            String odd = isP(s , i , i);
            String even = isP(s , i , i + 1);
            if (odd.length() > res.length()) res = odd;
            if (even.length() > res.length()) res = even;
        }
        return res;
    }

    private String isP(String s , int i , int j) {
        while (i >= 0 && j < s.length() && s.charAt(i) == s.charAt(j)) {
            i--;
            j++;
        }
        return s.substring(i + 1 , j);
    }

    public static void main (String [] args) {
        Solution sol = new Solution();
        System.out.println(sol.longestPalindrome("babad"));
    }
}