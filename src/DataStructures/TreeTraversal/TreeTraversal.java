package DataStructures.TreeTraversal;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

    public class TreeTraversal {
        class Node {
            int value;
            Node left, right;

            Node(int value) {
                this.value = value;
                left = right = null;
            }
        }

        private Node root;

        public void insert(int value) {
            root = insertRec(root, value);
        }

        private Node insertRec(Node root, int value) {
            if (root == null) {
                return new Node(value);
            }
            if (value < root.value)
                root.left = insertRec(root.left, value);
            else if (value > root.value)
                root.right = insertRec(root.right, value);
            return root;
        }

        public ArrayList<Integer> BFS() {
            ArrayList<Integer> results = new ArrayList<>();
            if (root == null) return results;

            Queue<Node> queue = new LinkedList<>();
            queue.add(root);

            while (!queue.isEmpty()) {
                Node currentNode = queue.remove();
                results.add(currentNode.value);

                if (currentNode.left != null)
                    queue.add(currentNode.left);

                if (currentNode.right != null)
                    queue.add(currentNode.right);
            }

            return results;
        }


        public ArrayList<Integer> DFSInOrder() {
            ArrayList<Integer> results = new ArrayList<>();

            class Traverse {
                Traverse(Node currentNode) {
                    if (currentNode.left != null)
                        new Traverse(currentNode.left);

                    results.add(currentNode.value);

                    if (currentNode.right != null)
                        new Traverse(currentNode.right);
                }
            }

            if (root != null)
                new Traverse(root);

            return results;
        }

        public ArrayList<Integer> DFSPreOrder() {
            ArrayList<Integer> results = new ArrayList<>();

            class Traverse {
                Traverse(Node currentNode) {
                    results.add(currentNode.value);

                    if (currentNode.left != null)
                        new Traverse(currentNode.left);

                    if (currentNode.right != null)
                        new Traverse(currentNode.right);
                }
            }

            if (root != null)
                new Traverse(root);

            return results;
        }

        public ArrayList<Integer> DFSPostOrder() {
            ArrayList<Integer> results = new ArrayList<>();

            class Traverse {
                Traverse(Node currentNode) {
                    if (currentNode.left != null)
                        new Traverse(currentNode.left);

                    if (currentNode.right != null)
                        new Traverse(currentNode.right);

                    results.add(currentNode.value);
                }
            }

            if (root != null)
                new Traverse(root);

            return results;
        }

    }