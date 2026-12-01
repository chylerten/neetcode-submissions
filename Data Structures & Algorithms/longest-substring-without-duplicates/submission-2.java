class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.isEmpty()){
            return 0;
        }
        int l = 0;
        int r = 1;
        int max = 1;
        HashSet<Character> chars = new HashSet<>();
        chars.add(s.charAt(l));
        while(r < s.length()){
            if(chars.contains(s.charAt(r))){
                chars.remove(s.charAt(l));
                l++;
            }
            else{
                chars.add(s.charAt(r));
                r++;
            }
            if(r - l > max){
                max = r - l;
            }
        }
        return max;
    }
}
