/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BinarySearchTree;

/**
 *
 * @author Admin
 */
public class binarySearch {
    
    class Node {
        String word;
        Node left, right;

        public Node(String word) {
            this.word = word;
            this.left = this.right = null;
        }
    }

    private Node root;
        
    public void insert(String word) {
        if (word == null || word.isEmpty()) return;
        root = insertRec(root, word);
    }

    private Node insertRec(Node root, String word) {
        if (root == null) {
            root = new Node(word);
            return root;
        }
        int compare = word.compareTo(root.word);
        if (compare < 0) {
            root.left = insertRec(root.left, word);
        } 
        else if (compare > 0) {
            root.right = insertRec(root.right, word);
        }
        return root;
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.word);
            inorderRec(root.right);
        }
    }

    private static String normalize(String word) {
        return word.replaceAll("[.,?!]", "").toLowerCase();
    }

    public static void main(String[] args) {
        binarySearch binary = new binarySearch();
        
        String[] words = {
            "I", "go", "to", "school", "by", "bus", ".", "The",
            "school", "is", "big", ".", "I", "like", "big", "school",
            "and", "big", "bus", "."
        };

        for (String word : words) {
            String cleanWord = normalize(word);
            if (!cleanWord.isEmpty()) {
                binary.insert(cleanWord);
            }
        }

        System.out.println("Unique Words:");
        binary.inorder();
    }
}
