
class Trie {

    class trinode {
        private trinode[] links;
        private final int R = 26;
        private boolean isEnd;

        public trinode() {
            links = new trinode[R];
        }

        public boolean containskey(char ch) {
            return links[ch - 'a'] != null;
        }

        public trinode get(char ch) {
            return links[ch - 'a'];
        }

        public void put(char ch, trinode node) {
            links[ch - 'a'] = node;
        }

        public boolean isEnd() {
            return isEnd;
        }

        public void setEnd() {
            isEnd = true;
        }
    }

    private trinode root;

    public Trie() {
        root = new trinode();
    }

    public void insert(String word) {
        trinode node = root;

        for (int i = 0; i < word.length(); i++) {
            char currentChar = word.charAt(i);

            if (!node.containskey(currentChar)) {
                node.put(currentChar, new trinode());
            }

            node = node.get(currentChar);
        }

        node.setEnd();
    }

    public trinode sp(String word) {
        trinode node = root;

        for (int i = 0; i < word.length(); i++) {
            char currentChar = word.charAt(i);

            if (!node.containskey(currentChar)) {
                return null;
            }

            node = node.get(currentChar);
        }

        return node;
    }

    public boolean search(String word) {
        trinode node = sp(word);

        return node != null && node.isEnd();
    }

    public boolean startsWith(String prefix) {
        return sp(prefix) != null;
    }
}
