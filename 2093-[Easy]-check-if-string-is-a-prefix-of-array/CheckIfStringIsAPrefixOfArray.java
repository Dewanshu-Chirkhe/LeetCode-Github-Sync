class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        StringBuilder sb = new StringBuilder();

        for(int i=0 ; i<n ; i++){
            sb.append(words[i]);
            System.out.println(sb);
            if(s.equals(sb.toString())) return true;
        }

        return false;
    }
}