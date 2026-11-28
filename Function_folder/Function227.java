import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Function227 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Store values using DFS
    static void storeValues(Node root, List<Integer> values) {

        if (root == null) {
            return;
        }

        values.add(root.data);

        storeValues(root.left, values);
        storeValues(root.right, values);
    }

    static Integer findKthLargest(Node root, int k) {

        List<Integer> values = new ArrayList<>();

        storeValues(root, values);

        // Remove duplicate values
        List<Integer> uniqueValues = new ArrayList<>();

        for (int value : values) {
            if (!uniqueValues.contains(value)) {
                uniqueValues.add(value);
            }
        }

        // Sort in descending order
        Collections.sort(uniqueValues, Collections.reverseOrder());

        // Validate k
        if (k <= 0 || k > uniqueValues.size()) {
            return null;
        }

        return uniqueValues.get(k - 1);
    }

    public static void main(String[] args) {

        Node root = new Node(10);

        root.left = new Node(5);
        root.right = new Node(20);

        root.left.left = new Node(2);
        root.left.right = new Node(8);

        root.right.right = new Node(30);

        int k = 2;

        Integer result = findKthLargest(root, k);

        if (result == null) {
            System.out.println("Invalid K");
        } else {
            System.out.println("Kth Largest Value: " + result);
        }
    }
}