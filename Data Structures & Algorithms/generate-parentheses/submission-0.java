class Solution {


    List<String> result = new ArrayList<>();

    public List<String> generateParenthesis(int n) {

        dfs(0, n, n, "", 2*n);

        return result;
    }


    void dfs(int i, int open, int closed, String str, int n) {

        if(open < 0 || open > closed) {
            return;
        }

        if(open == 0 && closed == 0) {
            result.add(new String(str));
            return;
        }

            // open
            str = str + "(";
            dfs(i+1, open-1, closed, str, n);
            str = str.substring(0, str.length() - 1);

            // closed
            str = str + ")";
            dfs(i+1, open, closed-1, str, n);
            str = str.substring(0, str.length() - 1);

    }
}
