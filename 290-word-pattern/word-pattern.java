class Solution {
    public boolean wordPattern(String pattern, String s) {

        String[] arr = s.trim().split("\\s+");
        char[] carr = pattern.toCharArray();

        if (carr.length != arr.length) {
            return false;
        }

        Map<Character, String> map1 = new HashMap<>();
        Map<String, Character> map2 = new HashMap<>();

        for (int i = 0; i < carr.length; i++) {

            char c = carr[i];
            String word = arr[i];

            if (map1.containsKey(c)) {
                if (!map1.get(c).equals(word)) {
                    return false;
                }
            }

            if (map2.containsKey(word)) {
                if (map2.get(word) != c) {
                    return false;
                }
            }

            map1.put(c, word);
            map2.put(word, c);
        }

        return true;
    }
}