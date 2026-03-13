package main.java.expressionTree;

/**
 * Représente un nœud dans l'arbre binaire d'expression.
 */
public class Node {
    private char value;
    private Node left;
    private Node right;

    public Node(char value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }

    public char getValue() { return value; }
    public Node getLeft() { return left; }
    public Node getRight() { return right; }
    public void setLeft(Node left) { this.left = left; }
    public void setRight(Node right) { this.right = right; }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}