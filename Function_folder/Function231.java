
import java.util.*;

public class Function231 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static void dfs(Node root, List<Integer> values) {

        if (root == null) {
            return;
        }

        values.add(root.data);

        dfs(root.left, values);
        dfs(root.right, values);
    }

    static Double findMedian(Node root) {

        List<Integer> values = new ArrayList<>();

        dfs(root, values);

        if (values.isEmpty()) {
            return null;
        }

        Collections.sort(values);

        int n = values.size();

        if (n % 2 == 1) {
            return (double) values.get(n / 2);
        }

        return (values.get(n / 2 - 1)
                + (double) values.get(n / 2)) / 2;
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.left.left = new Node(2);
        root.left.right = new Node(8);
        root.right.right = new Node(30);

        Double median = findMedian(root);

        if (median == null) {
            System.out.println("Tree is empty");
        } else {
            System.out.println("Median: " + median);
        }
    }
}
