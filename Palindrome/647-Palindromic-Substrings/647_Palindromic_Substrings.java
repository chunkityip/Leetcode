class solution {
    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += isP(s , i , i);
            count += isP(s , i , i + 1);
        }
        return count;
    }

    private int isP(String s , int i , int j) {
        int count= 0;
        while (i >= 0 && j < s.length() && s.charAt(i) == s.charAt(j)) {
            count++;
            i--;
            j++;
        }
        return count;
    }

    public static void main(String[] args) {
        solution sol = new solution();
        System.out.println(sol.countSubstrings("abc"));
        System.out.println(sol.countSubstrings("aaa"));
    }
}