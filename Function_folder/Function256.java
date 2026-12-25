
public class Function256 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int countDivisibleByTen(Node root) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.data % 10 == 0) {
            count = 1;
        }

        return count
            + countDivisibleByTen(root.left)
            + countDivisibleByTen(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(20);
        root.left = new Node(15);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(7);
        root.right.right = new Node(50);

        System.out.println(
            "Count: " + countDivisibleByTen(root)
        );
    }
}
