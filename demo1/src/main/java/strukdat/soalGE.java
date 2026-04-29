package strukdat;

import java.util.ArrayList;
import java.util.List;

public class soalGE<T> {
    private static class Node<T> {
        T data;
        List<Node<T>> children;

        Node(T data) {
            this.data = data;
            this.children = new ArrayList<>();
        }
    }

    private Node<T> root;

    // Previous method: prints all leaves left‑to‑right
    public void printLeaves() {
        printLeaves(root);
        System.out.println();
    }

    private void printLeaves(Node<T> node) {
        if (node == null) return;
        if (node.children.isEmpty()) {
            System.out.print(node.data + " ");
            return;
        }
        for (Node<T> child : node.children) {
            printLeaves(child);
        }
    }

    // NEW METHOD: prints all nodes at depth n (root depth = 0)
    public void printAtDepth(int n) {
        if (n < 0) {
            System.out.println("Depth cannot be negative.");
            return;
        }
        printAtDepth(root, 0, n);
        System.out.println(); // add a newline after output
    }

    private void printAtDepth(Node<T> node, int currentDepth, int targetDepth) {
        if (node == null) return;

        // If we reached the desired depth, print the node and stop going deeper
        if (currentDepth == targetDepth) {
            System.out.print(node.data + " ");
            return; // no need to visit children at this depth
        }

        // Otherwise, if we are still above the target depth, recurse into children
        if (currentDepth < targetDepth) {
            for (Node<T> child : node.children) {
                printAtDepth(child, currentDepth + 1, targetDepth);
            }
        }
        // If currentDepth > targetDepth, we do nothing (should not happen because we stop recursing)
    }

    // Example usage
    public static void main(String[] args) {
        // Build the same tree as before
        soalGE<Integer> tree = new soalGE<>();

        Node<Integer> rootNode = new Node<>(1);
        tree.root = rootNode;

        Node<Integer> nodeB = new Node<>(2);
        Node<Integer> nodeC = new Node<>(3);
        Node<Integer> nodeD = new Node<>(4);

        Node<Integer> nodeE = new Node<>(5);
        Node<Integer> nodeF = new Node<>(6);

        Node<Integer> nodeG = new Node<>(7);
        Node<Integer> nodeH = new Node<>(8);
        Node<Integer> nodeI = new Node<>(9);

        rootNode.children.add(nodeB);
        rootNode.children.add(nodeC);
        rootNode.children.add(nodeD);

        nodeB.children.add(nodeE);
        nodeB.children.add(nodeF);

        nodeD.children.add(nodeG);
        nodeD.children.add(nodeH);
        nodeD.children.add(nodeI);

        // Test printAtDepth
        System.out.print("Nodes at depth 0: ");
        tree.printAtDepth(0);  // Expected: 1

        System.out.print("Nodes at depth 1: ");
        tree.printAtDepth(1);  // Expected: 2 3 4

        System.out.print("Nodes at depth 2: ");
        tree.printAtDepth(2);  // Expected: 5 6 7 8 9

        System.out.print("Nodes at depth 3: ");
        tree.printAtDepth(3);  // (no nodes) prints nothing and then newline
    }
}