
public class Function233 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static class Result {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
    }

    static void dfs(Node root, Result result) {

        if (root == null) {
            return;
        }

        if (root.data > result.max) {
            result.max = root.data;
        }

        if (root.data < result.min) {
            result.min = root.data;
        }

        dfs(root.left, result);
        dfs(root.right, result);
    }

    static Integer findRange(Node root) {

        if (root == null) {
            return null;
        }

        Result result = new Result();

        dfs(root, result);

        return result.max - result.min;
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.left.left = new Node(2);
        root.left.right = new Node(8);
        root.right.right = new Node(30);

        Integer range = findRange(root);

        if (range == null) {
            System.out.println("Tree is empty");
        } else {
            System.out.println("Range: " + range);
        }
    }
}
