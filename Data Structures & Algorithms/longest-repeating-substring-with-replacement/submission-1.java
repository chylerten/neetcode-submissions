class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int r = 1;
        int[] arr = new int[26];
        int maxChar = s.charAt(l) - 'A';
        arr[maxChar]++;
        int max = 1;
        while(r <= s.length()){
            if(r - l - arr[maxChar] > k){
                arr[s.charAt(l) - 'A']--;
                for(int i = 0; i < 26; i++){
                    if(arr[i] > arr[maxChar]){
                        maxChar = i;
                    }
                }
                l++;
            }
            else{
                if(r - l > max){
                    max = r - l;
                }
                if(r < s.length()){
                    arr[s.charAt(r) - 'A']++;
                    if(arr[s.charAt(r) - 'A'] > arr[maxChar]){
                        maxChar = s.charAt(r) - 'A';
                    }
                }
                r++;
                
            }
        }
        return max;
    }
}
