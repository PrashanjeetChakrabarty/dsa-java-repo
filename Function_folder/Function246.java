
public class Function246 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean hasEvenDigits(int n) {

        int count = 0;

        n = Math.abs(n);

        if (n == 0) {
            return false;
        }

        while (n > 0) {
            count++;
            n /= 10;
        }

        return count % 2 == 0;
    }

    static int countEvenLength(Node root) {

        if (root == null) {
            return 0;
        }

        int count = hasEvenDigits(root.data) ? 1 : 0;

        return count
                + countEvenLength(root.left)
                + countEvenLength(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(12);
        root.left = new Node(345);
        root.right = new Node(6789);
        root.left.left = new Node(8);
        root.left.right = new Node(45);
        root.right.right = new Node(7);

        System.out.println(
            "Even-Length Nodes Count: " +
            countEvenLength(root)
        );
    }
}
