package br.com.kelvindev;

import br.com.kelvindev.record.InvertBinaryTreeInput;
import br.com.kelvindev.record.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvertBinaryTreeTest {

    @Test
    void deveInverterArvoreSimples() {
        // Monta árvore:
        //       1
        //      / \
        //     2   3
        TreeNode root = new TreeNode(1,
                new TreeNode(2, null, null),
                new TreeNode(3, null, null));

        InvertBinaryTreeInput input = new InvertBinaryTreeInput(root);
        InvertBinaryTree inverter = new InvertBinaryTree();

        TreeNode tree = inverter.solve(input);

        // Após inverter:
        //       1
        //      / \
        //     3   2
        assertEquals(1, tree.val());
        assertEquals(3, tree.left().val());
        assertEquals(2, tree.right().val());
    }

    @Test
    void deveRetornarNullQuandoArvoreVazia() {
        InvertBinaryTreeInput input = new InvertBinaryTreeInput(null);
        InvertBinaryTree inverter = new InvertBinaryTree();

        TreeNode tree = inverter.solve(input);

        assertNull(tree);
    }

    @Test
    void deveInverterArvoreComMaisNiveis() {
        // Monta árvore:
        //       4
        //      / \
        //     2   7
        //    / \ / \
        //   1  3 6  9
        TreeNode root = new TreeNode(4,
                new TreeNode(2,
                        new TreeNode(1, null, null),
                        new TreeNode(3, null, null)),
                new TreeNode(7,
                        new TreeNode(6, null, null),
                        new TreeNode(9, null, null)));

        InvertBinaryTreeInput input = new InvertBinaryTreeInput(root);
        InvertBinaryTree inverter = new InvertBinaryTree();

        TreeNode tree = inverter.solve(input);

        // Após inverter:
        //       4
        //      / \
        //     7   2
        //    / \ / \
        //   9  6 3  1
        assertEquals(4, tree.val());
        assertEquals(7, tree.left().val());
        assertEquals(2, tree.right().val());
        assertEquals(9, tree.left().left().val());
        assertEquals(6, tree.left().right().val());
        assertEquals(3, tree.right().left().val());
        assertEquals(1, tree.right().right().val());
    }
}