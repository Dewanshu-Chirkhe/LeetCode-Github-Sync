class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] ans = new String[n];

        int aliceCount = 0;
        int bobCount = 0;
        for(int i=0 ; i<n ; i++){
            boolean aliceNeeds = (i < n - 1 && rain[i] == 1 && rain[i + 1] == 1);
            boolean bobNeeds = (rain[i] == 1);

            if (aliceNeeds && bobNeeds) {
                if (aliceCount <= bobCount) {
                    ans[i] = "Alice";
                    aliceCount++;
                } else {
                    ans[i] = "Bob";
                    bobCount++;
                }
            }
            else if (aliceNeeds) {
                ans[i] = "Alice";
                aliceCount++;
            }
            else if (bobNeeds) {
                ans[i] = "Bob";
                bobCount++;
            }
            else {
                ans[i] = "None";
            }
        }

        return ans;
    }
}