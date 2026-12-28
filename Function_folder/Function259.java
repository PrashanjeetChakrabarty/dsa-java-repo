
public class Function259 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static long sumDivisibleByTwoOrThree(Node root) {

        if (root == null) {
            return 0;
        }

        long sum = 0;

        if (root.data % 2 == 0 || root.data % 3 == 0) {
            sum = root.data;
        }

        return sum
            + sumDivisibleByTwoOrThree(root.left)
            + sumDivisibleByTwoOrThree(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(12);
        root.left = new Node(10);
        root.right = new Node(7);

        root.left.left = new Node(9);
        root.left.right = new Node(5);
        root.right.right = new Node(18);

        System.out.println(
            "Sum: " + sumDivisibleByTwoOrThree(root)
        );
    }
}
