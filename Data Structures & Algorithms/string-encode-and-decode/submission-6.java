class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append("#").append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0, len = 0;
        while (i < str.length()) {
            if (Character.isDigit(str.charAt(i))) {
                len = len * 10 + (str.charAt(i) - '0');
                ++i;
            } else {
                ++i;
                list.add(str.substring(i, i + len));
                i = i + len;
                len = 0;
            }
        }
        return list;
    }
}
