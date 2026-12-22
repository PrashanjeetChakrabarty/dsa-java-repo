
public class Function253 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static long sumDivisibleByThree(Node root) {

        if (root == null) {
            return 0;
        }

        long sum = 0;

        if (root.data % 3 == 0) {
            sum = root.data;
        }

        return sum
            + sumDivisibleByThree(root.left)
            + sumDivisibleByThree(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(9);
        root.left = new Node(12);
        root.right = new Node(7);

        root.left.left = new Node(15);
        root.left.right = new Node(8);
        root.right.right = new Node(18);

        System.out.println(
            "Sum: " + sumDivisibleByThree(root)
        );
    }
}
