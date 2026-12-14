
public class Function244 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean isPalindrome(int n) {

        if (n < 0) {
            return false;
        }

        int original = n;
        int reversed = 0;

        while (n > 0) {

            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }

        return original == reversed;
    }

    static int countPalindromes(Node root) {

        if (root == null) {
            return 0;
        }

        int count = isPalindrome(root.data) ? 1 : 0;

        return count
                + countPalindromes(root.left)
                + countPalindromes(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(121);
        root.left = new Node(123);
        root.right = new Node(131);
        root.left.left = new Node(7);
        root.left.right = new Node(45);
        root.right.right = new Node(22);

        System.out.println(
            "Palindrome Nodes Count: " +
            countPalindromes(root)
        );
    }
}
