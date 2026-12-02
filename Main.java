//Name: YOGADHARSHINI S,Reg. no: 2117250020524//
package nine;
import java.util.*;

class TreeNode<T> {
    T data;
    TreeNode<T> left, right;
    TreeNode(T data) { this.data = data; }
}

public class Main<T> {
    TreeNode<T> root;

    void inOrder(TreeNode<T> n) {
        if (n == null) return;
        inOrder(n.left);
        System.out.print(n.data + " ");
        inOrder(n.right);
    }

    void preOrder(TreeNode<T> n) {
        if (n == null) return;
        System.out.print(n.data + " ");
        preOrder(n.left);
        preOrder(n.right);
    }

    void postOrder(TreeNode<T> n) {
        if (n == null) return;
        postOrder(n.left);
        postOrder(n.right);
        System.out.print(n.data + " ");
    }

    void BFS() {
        if (root == null) {
            System.out.print("Tree is empty");
            return;
        }
        Queue<TreeNode<T>> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode<T> n = q.poll();
            System.out.print(n.data + " ");
            if (n.left != null) q.add(n.left);
            if (n.right != null) q.add(n.right);
        }
    }

    void display(String type) {
        System.out.println("\n" + type + " Tree:");
        System.out.print("Inorder: ");
        inOrder(root);
        System.out.print("\nPreorder: ");
        preOrder(root);
        System.out.print("\nPostorder: ");
        postOrder(root);
        System.out.print("\nLevel Order: ");
        BFS();
        System.out.println("\n");
    }

    public static void main(String[] args) {
        // Integer tree
        Main<Integer> it = new Main<>();
        it.root = new TreeNode<>(1);
        it.root.left = new TreeNode<>(2);
        it.root.right = new TreeNode<>(3);
        it.root.left.left = new TreeNode<>(4);
        it.root.left.right = new TreeNode<>(5);
        it.root.right.left = new TreeNode<>(6);
        it.root.right.right = new TreeNode<>(7);
        it.display("Integer");

        // String tree
        Main<String> st = new Main<>();
        st.root = new TreeNode<>("A");
        st.root.left = new TreeNode<>("B");
        st.root.right = new TreeNode<>("C");
        st.root.left.left = new TreeNode<>("D");
        st.root.left.right = new TreeNode<>("E");
        st.root.right.left = new TreeNode<>("F");
        st.root.right.right = new TreeNode<>("G");
        st.display("String");

        // Character tree
        Main<Character> ct = new Main<>();
        ct.root = new TreeNode<>('a');
        ct.root.left = new TreeNode<>('b');
        ct.root.right = new TreeNode<>('c');
        ct.root.left.left = new TreeNode<>('d');
        ct.root.left.right = new TreeNode<>('e');
        ct.root.right.left = new TreeNode<>('f');
        ct.root.right.right = new TreeNode<>('g');
        ct.display("Character");

        System.out.println("----------------------------");
        System.out.println("Name: YOGADHARSHINI S");
        System.out.println("Reg. no: 2117250020524");
        System.out.println("----------------------------");
    }
}
