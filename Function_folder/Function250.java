
public class Function250{

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int countDivisibleByTwoAndThree(Node root) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.data % 2 == 0 && root.data % 3 == 0) {
            count = 1;
        }

        return count
            + countDivisibleByTwoAndThree(root.left)
            + countDivisibleByTwoAndThree(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(12);
        root.left = new Node(10);
        root.right = new Node(7);

        root.left.left = new Node(18);
        root.left.right = new Node(5);
        root.right.right = new Node(24);

        System.out.println(
            "Count: " + countDivisibleByTwoAndThree(root)
        );
    }
}
