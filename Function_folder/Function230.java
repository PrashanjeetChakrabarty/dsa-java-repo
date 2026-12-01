
import java.util.*;

public class Function230 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Integer kthSmallest(Node root, int k) {

        if (root == null) {
            return null;
        }

        Set<Integer> values = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();

        queue.add(root);

        // BFS Traversal
        while (!queue.isEmpty()) {

            Node current = queue.poll();

            values.add(current.data);

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        List<Integer> list = new ArrayList<>(values);

        // Sort in ascending order
        Collections.sort(list);

        if (k <= 0 || k > list.size()) {
            return null;
        }

        return list.get(k - 1);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.left.left = new Node(2);
        root.left.right = new Node(8);
        root.right.right = new Node(30);

        int k = 3;

        Integer result = kthSmallest(root, k);

        if (result == null) {
            System.out.println("Invalid K");
        } else {
            System.out.println("Kth Smallest Value: " + result);
        }
    }
}
