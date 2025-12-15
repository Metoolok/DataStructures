package DataStructures.TreeTraversal;
public class Main {
    public static void main(String[] args) {
       TreeTraversal tree = new TreeTraversal();

        // Binary Search Tree mantığıyla insert
        tree.insert(9);
        tree.insert(4);
        tree.insert(6);
        tree.insert(20);
        tree.insert(170);
        tree.insert(15);
        tree.insert(1);

        System.out.println("BFS (Level Order): " + tree.BFS());
        System.out.println("DFS InOrder (LNR): " + tree.DFSInOrder());
        System.out.println("DFS PreOrder (NLR): " + tree.DFSPreOrder());
        System.out.println("DFS PostOrder (LRN): " + tree.DFSPostOrder());
    }
}

