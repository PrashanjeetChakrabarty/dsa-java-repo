
public class Function264 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int countDivisibleBySeven(Node root) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.data % 7 == 0) {
            count = 1;
        }

        return count
            + countDivisibleBySeven(root.left)
            + countDivisibleBySeven(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(14);
        root.left = new Node(21);
        root.right = new Node(10);

        root.left.left = new Node(28);
        root.left.right = new Node(9);
        root.right.right = new Node(35);

        System.out.println(
            "Count: " + countDivisibleBySeven(root)
        );
    }
}
