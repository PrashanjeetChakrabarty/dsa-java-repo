
import java.util.*;

public class Function228 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static void dfs(Node root, Set<Integer> values) {
        if (root == null) {
            return;
        }

        values.add(root.data);

        dfs(root.left, values);
        dfs(root.right, values);
    }

    static Integer kthSmallest(Node root, int k) {
        Set<Integer> values = new HashSet<>();

        dfs(root, values);

        List<Integer> list = new ArrayList<>(values);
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

        int k = 2;

        Integer result = kthSmallest(root, k);

        if (result == null) {
            System.out.println("Invalid K");
        } else {
            System.out.println("Kth Smallest Value: " + result);
        }
    }
}
