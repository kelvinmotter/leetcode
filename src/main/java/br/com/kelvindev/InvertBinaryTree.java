package br.com.kelvindev;

import br.com.kelvindev.record.InvertBinaryTreeInput;
import br.com.kelvindev.record.TreeNode;


public class InvertBinaryTree {
    public TreeNode solve(InvertBinaryTreeInput input) {
        return invertTree(input.root());
    }

    private TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode left = invertTree(root.right());
        TreeNode right = invertTree(root.left());
        return new TreeNode(root.val(), left, right);
    }
}


