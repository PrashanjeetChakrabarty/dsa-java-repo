
public class Function236 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static long sumOfCubes(Node root) {

        if (root == null) {
            return 0;
        }

        long cube = (long) root.data
                  * root.data * root.data;

        return cube
                + sumOfCubes(root.left)
                + sumOfCubes(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.left.left = new Node(2);
        root.left.right = new Node(8);
        root.right.right = new Node(30);

        System.out.println(
            "Sum of Cubes: " + sumOfCubes(root)
        );
    }
}
