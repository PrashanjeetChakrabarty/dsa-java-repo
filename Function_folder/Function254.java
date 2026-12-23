
public class Function254 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int countDivisibleByFive(Node root) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.data % 5 == 0) {
            count = 1;
        }

        return count
            + countDivisibleByFive(root.left)
            + countDivisibleByFive(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(12);
        root.right = new Node(25);

        root.left.left = new Node(15);
        root.left.right = new Node(8);
        root.right.right = new Node(30);

        System.out.println(
            "Count: " + countDivisibleByFive(root)
        );
    }
}
