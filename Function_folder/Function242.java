
public class Function242 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean isArmstrong(int n) {

        if (n < 0) {
            return false;
        }

        int original = n;
        int digits = String.valueOf(n).length();
        long sum = 0;

        while (n > 0) {

            int digit = n % 10;
            sum += (long) Math.pow(digit, digits);
            n /= 10;
        }

        return sum == original;
    }

    static int countArmstrong(Node root) {

        if (root == null) {
            return 0;
        }

        int count = isArmstrong(root.data) ? 1 : 0;

        return count
                + countArmstrong(root.left)
                + countArmstrong(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(153);
        root.left = new Node(10);
        root.right = new Node(370);
        root.left.left = new Node(7);
        root.left.right = new Node(12);
        root.right.right = new Node(25);

        System.out.println(
            "Armstrong Nodes Count: " +
            countArmstrong(root)
        );
    }
}
