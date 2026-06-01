class BPlusNode {
    boolean isLeaf;
    int[] keys;
    BPlusNode[] children;
    BPlusNode next;
}

public class BPlusTree {

    static BPlusNode findLeaf(BPlusNode root, int key) {
        BPlusNode node = root;

        while (!node.isLeaf) {
            int i = 0;

            while (i < node.keys.length && key >= node.keys[i]) {
                i++;
            }

            node = node.children[i];
        }

        return node;
    }

    static int rangeCount(BPlusNode root, int lo, int hi) {

        BPlusNode leaf = findLeaf(root, lo);
        int count = 0;

        while (leaf != null) {

            for (int k : leaf.keys) {

                if (k >= lo && k <= hi)
                    count++;

                if (k > hi)
                    return count;
            }

            leaf = leaf.next;
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println("B+ Tree Range Count Implementation");
    }
}
