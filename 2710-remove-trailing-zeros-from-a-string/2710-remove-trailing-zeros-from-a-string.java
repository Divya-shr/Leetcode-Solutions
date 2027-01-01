class Solution {
    public String removeTrailingZeros(String num) {
        int trailing = 0;
        for(int i = num.length()-1; i >= 0; i--) {
            if(num.charAt(i) == '0') trailing++;
            else break;
        }
        return num.substring(0,num.length()-trailing);
    }
}