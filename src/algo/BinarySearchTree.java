package algo;

import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
//        System.out.println("printDFS");
//        printDFS(root);
        System.out.println("printBFS:");
        printBFS(root);
    }

    public static void printDFS(TreeNode root) {
        if(root != null){
            System.out.println("->"+root.val);
            printDFS(root.left);
            printDFS(root.right);
        }
    }
    
    public static void printBFS(TreeNode root) {
        System.out.println("1 printBFS:" + root.val);
        if(root == null) {
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        System.out.println("2 printBFS:" + q.size());
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            System.out.println("->"+node.val);
            if(node.left != null)
                q.add(node.left);
            if(node.right != null)
                q.add(node.right);
        }

    }

}

 class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

