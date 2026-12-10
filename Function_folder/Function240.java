
public class Function240 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean isPerfectSquare(int n) {

        if (n < 0) {
            return false;
        }

        int sqrt = (int) Math.sqrt(n);

        return sqrt * sqrt == n;
    }

    static int countPerfectSquares(Node root) {

        if (root == null) {
            return 0;
        }

        int count = isPerfectSquare(root.data) ? 1 : 0;

        return count
                + countPerfectSquares(root.left)
                + countPerfectSquares(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(16);
        root.right = new Node(7);
        root.left.left = new Node(9);
        root.left.right = new Node(8);
        root.right.right = new Node(25);

        System.out.println(
            "Perfect Square Nodes: " +
            countPerfectSquares(root)
        );
    }
}
