
public class Function257 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static long sumDivisibleByTen(Node root) {

        if (root == null) {
            return 0;
        }

        long sum = 0;

        if (root.data % 10 == 0) {
            sum = root.data;
        }

        return sum
            + sumDivisibleByTen(root.left)
            + sumDivisibleByTen(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(20);
        root.left = new Node(15);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(7);
        root.right.right = new Node(50);

        System.out.println(
            "Sum: " + sumDivisibleByTen(root)
        );
    }
}
