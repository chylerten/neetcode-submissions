class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] s1Arr = new int[26];
        for(int i = 0; i < s1.length(); i++){
            s1Arr[s1.charAt(i) - 'a']++;
        }
        int[] currArr = new int[26];
        int j = 0;
        for(int i = 0; i <= s2.length() - s1.length(); i++){
            while(j < i + s1.length()){
                currArr[s2.charAt(j) - 'a']++;
                j++;
            }
            System.out.println(j + "  " + i);
            System.out.println(Arrays.toString(s1Arr) + "\n" + Arrays.toString(currArr));
            if(Arrays.equals(s1Arr, currArr)){
                return true;
            }
            currArr[s2.charAt(i) - 'a']--;
        }
        return false;
    }
}
