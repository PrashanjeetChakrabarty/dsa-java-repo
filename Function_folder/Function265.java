
public class Function265 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static long sumDivisibleBySeven(Node root) {

        if (root == null) {
            return 0;
        }

        long sum = 0;

        if (root.data % 7 == 0) {
            sum = root.data;
        }

        return sum
            + sumDivisibleBySeven(root.left)
            + sumDivisibleBySeven(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(14);
        root.left = new Node(21);
        root.right = new Node(10);

        root.left.left = new Node(28);
        root.left.right = new Node(9);
        root.right.right = new Node(35);

        System.out.println(
            "Sum: " + sumDivisibleBySeven(root)
        );
    }
}
