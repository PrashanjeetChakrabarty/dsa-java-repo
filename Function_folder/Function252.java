
public class Function252 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int countDivisibleByThree(Node root) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.data % 3 == 0) {
            count = 1;
        }

        return count
            + countDivisibleByThree(root.left)
            + countDivisibleByThree(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(9);
        root.left = new Node(12);
        root.right = new Node(7);

        root.left.left = new Node(15);
        root.left.right = new Node(8);
        root.right.right = new Node(18);

        System.out.println(
            "Count: " + countDivisibleByThree(root)
        );
    }
}
