class Solution {
    public static void main(String[] args) {
        char[] text = "hello".toCharArray();
        new Solution().reverseString(text);
        System.out.println(text);
    }

    public void reverseString(char[] s) {
        int left = 0 , right = s.length - 1;
        while (left < right) {
            char temp;
            temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
}