class Solution {
    public String getSmallestString(int n, int k) {
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            int m = (int)Math.ceil((double)k /26);
            if (n > m) {
                sb.append('a');
                k -= 1;
            }
            else if (n == m) {
                int mod = k % 26;
                if (mod == 0) {
                    sb.append('z');
                    k -= 26;
                }
                else {
                    char c = (char) ('a' + mod - 1); 
                    k -= mod;
                    sb.append(c);
                }
            }
            else {
                sb.append('z');
                k -= 26;
            }
            n -= 1;
        }
        return sb.toString();
    }
}