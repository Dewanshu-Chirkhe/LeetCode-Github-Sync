class Solution {
    public int getReverse(int ele){
        int rev = 0;
        while(ele != 0){
            int digit = ele % 10;
            rev = rev * 10 + digit;
            ele /= 10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        int n = nums.length;

        Set<Integer> set = new HashSet<>();
        for(int ele : nums) set.add(ele);

        for(int ele : set){
            int rev = getReverse(ele);
            if(!set.contains(rev)) return ele;
        }   

        return -1;
    }
}