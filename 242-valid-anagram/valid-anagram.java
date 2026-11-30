class Solution {
    public boolean isAnagram(String s1, String s2) {
        if(s1.length() !=s2.length()) return false;
        int[] freq1 = new int[26];

        for(int i = 0; i < s1.length(); i++){
            freq1[s1.charAt(i) - 'a']++;
            freq1[s2.charAt(i) - 'a']--;
        }
          for(int i : freq1){
              if(i != 0){
                return false;
              }
          }
          return true;
    }
}