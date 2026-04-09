import java.util.Scanner;
class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;
    public TreeNode(int key) {
        this.data = key;
        this.left = null;
        this.right = null;
    }
}
class BST {
   public TreeNode insert(TreeNode root, int key) {
        if (root == null) {
            return new TreeNode(key);
        }
        if (key < root.data) {
            root.left = insert(root.left, key);
        } 
        else if (key > root.data) {
            root.right = insert(root.right, key);
        }
        return root;
    }
}
public class BinarySearchTree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of nodes in the BST:");
        int n = sc.nextInt();
        TreeNode root = null;
        BST tree = new BST();
        for (int i = 0; i < n; i++) {
            int key = sc.nextInt();
            root = tree.insert(root, key);
        }
        System.out.println("BST created successfully");
        System.out.println("Inorder :");
        inorder(root);
        System.out.println("\nPreorder :");
        preorder(root);
        System.out.println("\nPostorder :");
        postorder(root);
    }
    public static void inorder(TreeNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
       public static void preorder(TreeNode root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }
       public static void postorder(TreeNode root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }
}