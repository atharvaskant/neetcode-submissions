class Solution {

    List<String> result = new ArrayList<>();

    Map<Integer, String> map = new HashMap<>();

    public List<String> letterCombinations(String digits) {
        map.put(2, "abc");
        map.put(3, "def");
        map.put(4, "ghi");
        map.put(5, "jkl");
        map.put(6, "mno");
        map.put(7, "pqrs");
        map.put(8, "tuv");
        map.put(9, "wxyz");

        if(!digits.isEmpty()) {
            dfs(0, digits, "");
        }

        return result; 
    }

    void dfs(int i, String digits, String str) {

        if(i == digits.length()) {
            result.add(new String(str));
            return;
        }

        int digit = digits.charAt(i) - '0';
        String options = map.get(digit);

        for(char ch:options.toCharArray()) {
            str = str + ch;
            dfs(i+1, digits, str);
            str = str.substring(0, str.length() - 1);
        }

    }

}
