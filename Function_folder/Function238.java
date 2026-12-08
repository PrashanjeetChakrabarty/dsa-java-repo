
public class Function238 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    static int countPrime(Node root) {

        if (root == null) {
            return 0;
        }

        int count = isPrime(root.data) ? 1 : 0;

        return count
                + countPrime(root.left)
                + countPrime(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(7);
        root.left.left = new Node(2);
        root.left.right = new Node(8);
        root.right.right = new Node(9);

        System.out.println(
            "Prime Nodes Count: " + countPrime(root)
        );
    }
}
