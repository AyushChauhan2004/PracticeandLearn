class Solution {
    public boolean isAnagram(String s1, String s2) {
        if(s1.length() !=s2.length()) return false;
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for(char c : s1.toCharArray()){
            freq1[c - 'a']++;
        }
        for(char c : s2.toCharArray()){
            freq2[c - 'a']++;
        }
        return Arrays.equals(freq1,freq2);
    }
}