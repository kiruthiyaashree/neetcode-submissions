class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> anagram_string_s = new HashMap<>();
        Map<Character, Integer> anagram_string_t = new HashMap<>();
        if (s.length() != t.length()) {
            return false;
        } else {
            for (int i = 0; i < s.length(); i++) {
                anagram_string_s.put(
                    s.charAt(i), anagram_string_s.getOrDefault(s.charAt(i), 0) + 1);
            }
            for (int i = 0; i < t.length(); i++) {
                anagram_string_t.put(
                    t.charAt(i), anagram_string_t.getOrDefault(t.charAt(i), 0) + 1);
            }
            return anagram_string_s.equals(anagram_string_t);
        }
    }
}
