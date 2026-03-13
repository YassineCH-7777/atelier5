package main.java.expressionTree;

import java.util.Stack;

/**
 * Arbre binaire d'expression arithmétique.
 * Construit à partir d'une expression en notation postfixe (postorder).
 */
public class ExpressionTree {
    private Node root;

    public ExpressionTree() {
        this.root = null;
    }

    /**
     * Construit l'arbre à partir d'une expression postfixe.
     * Ex: "ABC*+D/" => A + B * C / D
     *
     * @param postfix l'expression en notation postfixe (tokens séparés par des espaces)
     */
    public void buildFromPostfix(String postfix) {
        Stack<Node> stack = new Stack<>();
        String[] tokens = postfix.trim().split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;
            char ch = token.charAt(0);

            if (isOperator(ch) && token.length() == 1) {
                // Opérateur : on retire deux nœuds de la pile
                Node node = new Node(ch);

                if (stack.size() < 2) {
                    throw new IllegalArgumentException(
                        "Expression postfixe invalide : pas assez d'opérandes pour l'opérateur '" + ch + "'"
                    );
                }

                node.setRight(stack.pop()); // operande droite en premier
                node.setLeft(stack.pop());  // operande gauche ensuite
                stack.push(node);
            } else {
                // Opérande : on crée un nœud feuille pour chaque caractère du token
                for (char c : token.toCharArray()) {
                    stack.push(new Node(c));
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Expression postfixe invalide.");
        }

        this.root = stack.pop();
    }

    /**
     * Parcours en ordre (inorder) → produit la notation infixe.
     */
    public String inorder() {
        StringBuilder sb = new StringBuilder();
        inorderHelper(root, sb);
        return sb.toString().trim();
    }

    private void inorderHelper(Node node, StringBuilder sb) {
        if (node == null) return;

        boolean needParens = !node.isLeaf() && node.getLeft() != null;

        if (!node.isLeaf()) sb.append("(");
        inorderHelper(node.getLeft(), sb);
        sb.append(" ").append(node.getValue()).append(" ");
        inorderHelper(node.getRight(), sb);
        if (!node.isLeaf()) sb.append(")");
    }

    /**
     * Parcours en ordre simplifié sans parenthèses redondantes.
     */
    public String inorderSimple() {
        StringBuilder sb = new StringBuilder();
        inorderSimpleHelper(root, sb);
        return sb.toString().trim();
    }

    private void inorderSimpleHelper(Node node, StringBuilder sb) {
        if (node == null) return;
        inorderSimpleHelper(node.getLeft(), sb);
        sb.append(node.getValue()).append(" ");
        inorderSimpleHelper(node.getRight(), sb);
    }

    /**
     * Parcours en postordre → redonne l'expression postfixe.
     */
    public String postorder() {
        StringBuilder sb = new StringBuilder();
        postorderHelper(root, sb);
        return sb.toString().trim();
    }

    private void postorderHelper(Node node, StringBuilder sb) {
        if (node == null) return;
        postorderHelper(node.getLeft(), sb);
        postorderHelper(node.getRight(), sb);
        sb.append(node.getValue()).append(" ");
    }

    /**
     * Parcours en préordre (preorder) → notation préfixe.
     */
    public String preorder() {
        StringBuilder sb = new StringBuilder();
        preorderHelper(root, sb);
        return sb.toString().trim();
    }

    private void preorderHelper(Node node, StringBuilder sb) {
        if (node == null) return;
        sb.append(node.getValue()).append(" ");
        preorderHelper(node.getLeft(), sb);
        preorderHelper(node.getRight(), sb);
    }

    /**
     * Évalue l'expression (fonctionne si les feuilles sont des chiffres).
     */
    public double evaluate() {
        if (root == null) throw new IllegalStateException("L'arbre est vide.");
        return evaluateHelper(root);
    }

    private double evaluateHelper(Node node) {
        if (node.isLeaf()) {
            return Character.getNumericValue(node.getValue());
        }

        double left  = evaluateHelper(node.getLeft());
        double right = evaluateHelper(node.getRight());

        switch (node.getValue()) {
            case '+': return left + right;
            case '-': return left - right;
            case '*': return left * right;
            case '/':
                if (right == 0) throw new ArithmeticException("Division par zéro.");
                return left / right;
            default:
                throw new IllegalArgumentException("Opérateur inconnu : " + node.getValue());
        }
    }

    /**
     * Affichage arborescent de l'arbre dans la console.
     */
    public void printTree() {
        printTreeHelper(root, "", true);
    }

    private void printTreeHelper(Node node, String prefix, boolean isLeft) {
        if (node == null) return;
        System.out.println(prefix + (isLeft ? "|-- " : "+-- ") + node.getValue());
        if (!node.isLeaf()) {
            printTreeHelper(node.getLeft(),  prefix + (isLeft ? "|   " : "    "), true);
            printTreeHelper(node.getRight(), prefix + (isLeft ? "|   " : "    "), false);
        }
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    public Node getRoot() { return root; }
}