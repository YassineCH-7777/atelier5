package main.java.expressionTree;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Classe principale pour tester l'arbre binaire d'expression.
 */
public class Main {

    public static void main(String[] args) throws Exception {
        // Force UTF-8 output (fixes encoding issues on Windows)
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        System.out.println("========================================");
        System.out.println("   Arbre Binaire d'Expression           ");
        System.out.println("========================================\n");

        // --- Test 1 : Expression du sujet ---
        System.out.println("=== Test 1 : A B C * + D / ===");
        ExpressionTree tree1 = new ExpressionTree();
        tree1.buildFromPostfix("A B C * + D /");

        System.out.println("Postfixe donne   : A B C * + D /");
        System.out.println("Infixe (inorder) : " + tree1.inorderSimple());
        System.out.println("Prefixe (preorder): " + tree1.preorder());
        System.out.println("Postfixe (postorder): " + tree1.postorder());
        System.out.println("\nStructure de l'arbre :");
        tree1.printTree();

        // --- Test 2 : Expression numerique évaluable ---
        System.out.println("\n=== Test 2 : 3 + ((5+9)*2) -> postfixe : 3 5 9 + 2 * + ===");
        ExpressionTree tree2 = new ExpressionTree();
        tree2.buildFromPostfix("3 5 9 + 2 * +");

        System.out.println("Postfixe donne   : 3 5 9 + 2 * +");
        System.out.println("Infixe (inorder) : " + tree2.inorderSimple());
        System.out.println("Prefixe (preorder): " + tree2.preorder());
        System.out.println("Resultat evalue  : " + (int) tree2.evaluate());
        System.out.println("\nStructure de l'arbre :");
        tree2.printTree();

        // --- Test 3 : Expression simple ---
        System.out.println("\n=== Test 3 : 6 2 / ===");
        ExpressionTree tree3 = new ExpressionTree();
        tree3.buildFromPostfix("6 2 /");

        System.out.println("Postfixe donne   : 6 2 /");
        System.out.println("Infixe (inorder) : " + tree3.inorderSimple());
        System.out.println("Resultat evalue  : " + tree3.evaluate());
        System.out.println("\nStructure de l'arbre :");
        tree3.printTree();

        // --- Test 4 : Expression plus complexe ---
        System.out.println("\n=== Test 4 : 5 1 2 + 4 * + 3 - ===");
        ExpressionTree tree4 = new ExpressionTree();
        tree4.buildFromPostfix("5 1 2 + 4 * + 3 -");

        System.out.println("Postfixe donne   : 5 1 2 + 4 * + 3 -");
        System.out.println("Infixe (inorder) : " + tree4.inorderSimple());
        System.out.println("Resultat evalue  : " + (int) tree4.evaluate()); // = 5 + (1+2)*4 - 3 = 14
        System.out.println("\nStructure de l'arbre :");
        tree4.printTree();

        System.out.println("\n========================================");
        System.out.println("   Tests termines avec succes !         ");
        System.out.println("========================================");
    }
}