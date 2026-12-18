
public class Function249 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean hasOddDigits(int n) {

        n = Math.abs(n);
        int count = 0;

        if (n == 0) {
            return true;
        }

        while (n > 0) {
            count++;
            n /= 10;
        }

        return count % 2 != 0;
    }

    static long sumOddLength(Node root) {

        if (root == null) {
            return 0;
        }

        long sum = hasOddDigits(root.data)
                ? root.data : 0;

        return sum
                + sumOddLength(root.left)
                + sumOddLength(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(12);
        root.left = new Node(345);
        root.right = new Node(6789);
        root.left.left = new Node(8);
        root.left.right = new Node(45);
        root.right.right = new Node(7);

        System.out.println(
            "Sum of Odd-Length Nodes: " +
            sumOddLength(root)
        );
    }
}
