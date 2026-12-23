class Solution {
    public String minWindow(String s, String t) {
        int[] key = new int['z' - 'A' + 1];
        int[] current = new int['z' - 'A' + 1];
        int have = 0;
        int need = 0;
        String min = ""; 
        for(int i = 0; i < t.length(); i++){
            if(key[t.charAt(i) - 'A'] == 0){
                need++;
            }
            key[t.charAt(i) - 'A']++;
        }
        int j = 0;
        for(int i = 0; i <= s.length() - t.length(); i++){
            while(j < s.length() && have != need){
                current[s.charAt(j) - 'A']++;
                if(current[s.charAt(j) - 'A'] == key[s.charAt(j) - 'A']){
                    have++;
                }
                j++;
            }
            if(have == need){
                if(min.isEmpty() || min.length() > j - i){
                    min = s.substring(i, j);
                }
            }
            current[s.charAt(i) - 'A']--;
            if(current[s.charAt(i) - 'A'] == key[s.charAt(i) - 'A'] - 1){
                    have--;
            }
        }
        return min;
    }
}
