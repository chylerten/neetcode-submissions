class Solution {
    public String minWindow(String s, String t) {
        int[] key = new int['z' - 'A' + 1];
        int[] current = new int['z' - 'A' + 1];
        String min = ""; 
        for(int i = 0; i < t.length(); i++){
            key[t.charAt(i) - 'A']++;
        }
        int j = 0;
        for(int i = 0; i <= s.length() - t.length(); i++){
            while(j < s.length() && !isValid(key, current)){
                current[s.charAt(j) - 'A']++;
                j++;
            }
            if(isValid(key, current)){
                if(min.isEmpty() || min.length() > j - i){
                    min = s.substring(i, j);
                }
            }
            current[s.charAt(i) - 'A']--;
        }
        return min;
    }
    private boolean isValid(int[] key, int[] current){
        for(int i = 0; i < key.length; i++){
            if(key[i] > current[i]){
                return false;
            }
        }
        return true;
    }
}
