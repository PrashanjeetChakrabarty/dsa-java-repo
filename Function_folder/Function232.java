
public class Function232 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static class Result {
        long sum = 0;
        int count = 0;
    }

    static void dfs(Node root, Result result) {

        if (root == null) {
            return;
        }

        result.sum += root.data;
        result.count++;

        dfs(root.left, result);
        dfs(root.right, result);
    }

    static Double findMean(Node root) {

        Result result = new Result();

        dfs(root, result);

        if (result.count == 0) {
            return null;
        }

        return (double) result.sum / result.count;
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.left.left = new Node(2);
        root.left.right = new Node(8);
        root.right.right = new Node(30);

        Double mean = findMean(root);

        if (mean == null) {
            System.out.println("Tree is empty");
        } else {
            System.out.println("Mean: " + mean);
        }
    }
}
