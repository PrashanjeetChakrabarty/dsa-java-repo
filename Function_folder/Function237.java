
public class Function237 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static long sumAbsolute(Node root) {

        if (root == null) {
            return 0;
        }

        long value = Math.abs((long) root.data);

        return value
                + sumAbsolute(root.left)
                + sumAbsolute(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(-10);
        root.left = new Node(5);
        root.right = new Node(-20);
        root.left.left = new Node(-2);
        root.left.right = new Node(8);
        root.right.right = new Node(30);

        System.out.println(
            "Sum of Absolute Values: " + sumAbsolute(root)
        );
    }
}
