class Solution {
    public int reverseDegree(String s) {
        int ans  = 0;

        for(int i =0; i < s.length();i++){
            char c= s.charAt(i);
            int val = 'z' - c +1;
            int pos = i+1;

            ans += val * pos;
        }
        return ans;
    }
}