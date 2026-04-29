package strukdat;

import java.util.ArrayList;
import java.util.List;

public class soalEF<T> {
    private static class Node<T> {
        T data;
        List<Node<T>> children;

        Node(T data) {
            this.data = data;
            this.children = new ArrayList<>();
        }
    }

    private Node<T> root;
    public void printLeaves() {
        printLeaves(root);
        System.out.println();   
    }

    private void printLeaves(Node<T> node) {
        if (node == null) {
            return;
        }
        if (node.children.isEmpty()) {
            System.out.print(node.data + " ");
            return;
        }
        for (Node<T> child : node.children) {
            printLeaves(child);
        }
    }

public static void main(String[] args) {
    soalEF<Integer> tree = new soalEF<>();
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

    System.out.print("Leaf nodes (left to right): ");
    tree.printLeaves();
    }
}

