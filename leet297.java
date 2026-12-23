
import java.util.*;

public class Codec {

    // Encodes a tree to a single string.
    public String getthenode(TreeNode node, String str) {

        if (node == null) {
            str += "null,";
            return str;
        }

        str += String.valueOf(node.val) + ",";

        str = getthenode(node.left, str);
        str = getthenode(node.right, str);

        return str;
    }

    public String serialize(TreeNode root) {
        return getthenode(root, "");
    }


    // Decodes your encoded data to tree.
    public TreeNode getthestring(LinkedList<String> str) {

        if (str.getFirst().equals("null")) {
            str.removeFirst();
            return null;
        }

        TreeNode root = new TreeNode(
            Integer.valueOf(str.removeFirst())
        );

        root.left = getthestring(str);
        root.right = getthestring(str);

        return root;
    }

    public TreeNode deserialize(String data) {

        String[] strArray = data.split(",");
        LinkedList<String> strList =
            new LinkedList<>(Arrays.asList(strArray));

        return getthestring(strList);
    }
}
