
public class Function239 {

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

    static long sumPrime(Node root) {

        if (root == null) {
            return 0;
        }

        long sum = isPrime(root.data) ? root.data : 0;

        return sum
                + sumPrime(root.left)
                + sumPrime(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(7);
        root.left.left = new Node(2);
        root.left.right = new Node(8);
        root.right.right = new Node(9);

        System.out.println(
            "Sum of Prime Nodes: " + sumPrime(root)
        );
    }
}
