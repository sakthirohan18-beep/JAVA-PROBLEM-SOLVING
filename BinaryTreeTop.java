import java.util.*;
import java.util.LinkedList;
class Node {
    int data;
    Node left, right;
    Node(int item) {
        data = item;
        left = right = null;
    }
}
public class BinaryTreeTop {
    Node root;
    static class Pair {
        Node node;
        int hd;
        Pair(Node n, int h) {
            node = n;
            hd = h;
        }
    }
    void topView() {
        if (root == null) return;
        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(root, 0));
        while (!queue.isEmpty()) {
            Pair p = queue.poll();
            if (!map.containsKey(p.hd)) {
                map.put(p.hd, p.node.data);
            }
            if (p.node.left != null) queue.add(new Pair(p.node.left, p.hd - 1));
            if (p.node.right != null) queue.add(new Pair(p.node.right, p.hd + 1));
        }
        for (int value : map.values()) {
            System.out.print(value + " ");
        }
    }
}
 