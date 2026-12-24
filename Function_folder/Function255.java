
public class Function255 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static long sumDivisibleByFive(Node root) {

        if (root == null) {
            return 0;
        }

        long sum = 0;

        if (root.data % 5 == 0) {
            sum = root.data;
        }

        return sum
            + sumDivisibleByFive(root.left)
            + sumDivisibleByFive(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(12);
        root.right = new Node(25);

        root.left.left = new Node(15);
        root.left.right = new Node(8);
        root.right.right = new Node(30);

        System.out.println(
            "Sum: " + sumDivisibleByFive(root)
        );
    }
}
