class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);

        for(int i=1 ; i<n ; i+=2){
            char prev = sb.charAt(i-1);
            int curr = sb.charAt(i) -'0';
            sb.setCharAt(i, (char)(prev+curr));
        }

        return sb.toString();
    }
}