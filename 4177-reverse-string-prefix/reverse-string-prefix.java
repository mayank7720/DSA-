class Solution {
    public String reversePrefix(String s, int k) {
        char[] chars = s.toCharArray();

        int st = 0;
        int end = k - 1;

        while(st < end){
            char temp = chars[st];
            chars[st] = chars[end];
            chars[end] = temp;

            st++;
            end--;
        }
        return new String(chars);
    }
}