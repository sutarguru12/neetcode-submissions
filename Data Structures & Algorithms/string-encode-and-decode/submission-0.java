class Solution {

    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();

        for(String s : strs){
            res.append(s.length()).append("#").append(s);
        }
        return res.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();

        int i = 0;

        while(i < str.length()){
            int j = str.indexOf("#", i);
            int len = Integer.parseInt(str.substring(i, j));
            int start = j + 1;
            decoded.add(str.substring(start, start + len));
            i = start + len;
        }
        return decoded;
    }
}
