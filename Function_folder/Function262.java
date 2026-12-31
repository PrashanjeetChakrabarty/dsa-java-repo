
public class Function262 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int countDivisibleByFour(Node root) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.data % 4 == 0) {
            count = 1;
        }

        return count
            + countDivisibleByFour(root.left)
            + countDivisibleByFour(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(16);
        root.left = new Node(12);
        root.right = new Node(7);

        root.left.left = new Node(20);
        root.left.right = new Node(9);
        root.right.right = new Node(24);

        System.out.println(
            "Count: " + countDivisibleByFour(root)
        );
    }
}
