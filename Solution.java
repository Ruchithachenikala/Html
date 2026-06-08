class Solution {
    public void toUpperCase(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32);
            }

            result += ch;
        }
        System.out.println(result);
    }
    public static void main(String[] args) {
        Solution sol= new Solution();
        String input = "Hello World!";
        sol.toUpperCase(input);
    }
}