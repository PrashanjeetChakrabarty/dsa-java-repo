
public class Function263 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static long sumDivisibleByFour(Node root) {

        if (root == null) {
            return 0;
        }

        long sum = 0;

        if (root.data % 4 == 0) {
            sum = root.data;
        }

        return sum
            + sumDivisibleByFour(root.left)
            + sumDivisibleByFour(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(16);
        root.left = new Node(12);
        root.right = new Node(7);

        root.left.left = new Node(20);
        root.left.right = new Node(9);
        root.right.right = new Node(24);

        System.out.println(
            "Sum: " + sumDivisibleByFour(root)
        );
    }
}
