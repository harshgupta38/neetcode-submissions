class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        for (String str : strs) {
            String hash = hash(str);
            if (map.containsKey(hash)) {
                list.get(map.get(hash)).add(str);
            } else {
                map.put(hash, list.size());
                List<String> l = new ArrayList<>();
                l.add(str);
                list.add(l);
            }
        }
        return list;
    }

    private String hash(String s) {
        char[] freq = new char[26];
        for (char ch : s.toCharArray()) ++freq[ch - 'a'];
        return new String(freq);
    }
}
