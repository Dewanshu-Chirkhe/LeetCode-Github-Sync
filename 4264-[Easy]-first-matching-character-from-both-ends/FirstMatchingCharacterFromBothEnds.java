class Solution {
    public int firstMatchingIndex(String s) {
        char[] ch = s.toCharArray();
        int i = 0;
        int n = s.length();

        while(i <= n/2){
            if(ch[i] == ch[n - i - 1]) return i;
            i++;
        }

        return -1;
    }
}