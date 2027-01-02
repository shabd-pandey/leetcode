import java.util.*;

class Trienode {
    Map<Character, Trienode> children = new HashMap<>();
    boolean word = false;

    public Trienode() {}
}

class WordDictionary {
    Trienode trie;

    public WordDictionary() {
        trie = new Trienode();
    }

    public void addWord(String word) {
        Trienode node = trie;

        for (char ch : word.toCharArray()) {
            if (!node.children.containsKey(ch)) {
                node.children.put(ch, new Trienode());
            }

            node = node.children.get(ch);
        }

        node.word = true;
    }

    public boolean searchinnode(String word, Trienode node) {

        for (int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            // Wildcard condition
            if (ch == '.') {

                for (Trienode child : node.children.values()) {

                    if (searchinnode(word.substring(i + 1), child)) {
                        return true;
                    }
                }

                return false;
            }

            // Normal character condition
            else {

                if (!node.children.containsKey(ch)) {
                    return false;
                }

                node = node.children.get(ch);
            }
        }

        return node.word;
    }

    public boolean search(String word) {
        return searchinnode(word, trie);
    }
}
