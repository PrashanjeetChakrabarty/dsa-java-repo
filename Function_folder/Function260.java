
public class Function250 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int countDivisible(Node root, int k) {

        if (k == 0) {
            throw new IllegalArgumentException(
                "Divisor cannot be zero"
            );
        }

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.data % k == 0) {
            count = 1;
        }

        return count
            + countDivisible(root.left, k)
            + countDivisible(root.right, k);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(15);
        root.right = new Node(7);

        root.left.left = new Node(20);
        root.left.right = new Node(25);
        root.right.right = new Node(30);

        int k = 5;

        System.out.println(
            "Count: " + countDivisible(root, k)
        );
    }
}
