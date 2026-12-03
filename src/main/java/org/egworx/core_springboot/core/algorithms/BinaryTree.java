package org.egworx.core_springboot.core.algorithms;

public class BinaryTree {
    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
            right = null;
            left = null;
        }
    }
    
    Node root;
    
    public static void main(String[] args) {
        
    }

    public void ins(int value) {
        root = insTraverse(root, value);
    }

    private Node insTraverse(Node current, int value) {

        if (current == null) {
            return new Node(value);
        }

        if (value < current.value) {
            current.left = insTraverse(current.left, value);
        } else if (value > current.value) {
            current.right = insTraverse(current.right, value);
        }

        return current;
    }
    
    public void del(int value) {
        root = delTraverse(root, value);
    }

    private Node delTraverse(Node current, int value) {
        if (current == null) {
            return null;
        }

        if (value == current.value) {
            // Case 1: no children
            if (current.left == null && current.right == null) {
                return null;
            }

            // Case 2: only 1 child
            if (current.right == null) {
                return current.left;
            }

            if (current.left == null) {
                return current.right;
            }

            // Case 3: 2 children
            int smallestValue = findSmallestValue(current.right);
            current.value = smallestValue;
            current.right = delTraverse(current.right, smallestValue);
            
            return current;
        }
        
        if (value < current.value) {
            current.left = delTraverse(current.left, value);
            return current;
        }

        current.right = delTraverse(current.right, value);
        
        return current;
    }

    private int findSmallestValue(Node root) {
        return root.left == null ? root.value : findSmallestValue(root.left);
    }
}
