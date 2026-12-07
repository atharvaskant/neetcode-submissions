
class TrieNode {

    char ch;
    TrieNode[] map;
    boolean terminal;

    TrieNode(char ch) {
        this.ch = ch;
        map = new TrieNode[26];
    }

}


class PrefixTree {

    TrieNode root;

    public PrefixTree() {

        root = new TrieNode('\0');
         
    }

    public void insert(String word) {

        TrieNode temp = root;


        for(char ch: word.toCharArray()) {

            if(temp.map[ch - 'a'] == null) {
                TrieNode create = new TrieNode(ch);
                temp.map[ch - 'a'] = create;
            }

            temp = temp.map[ch - 'a' ];

        }
        temp.terminal = true;

    }

    public boolean search(String word) {

        TrieNode temp = root;

        for(char ch:word.toCharArray()) {
            if(temp.map[ch -'a'] == null) {
                return false;
            }
            temp = temp.map[ch-'a'];
        }

        return temp.terminal;

    }

    public boolean startsWith(String prefix) {
        TrieNode temp = root;

        for(char ch:prefix.toCharArray()) {
            if(temp.map[ch -'a'] == null) {
                return false;
            }
            temp = temp.map[ch-'a'];
        }

        return true;
    }
}
