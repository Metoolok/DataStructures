package DataStructures.RevursiveBinarySearchTree;

public class Main {

    public static void main(String[] args) {

        RecursiveBinarySearchTree myBST = new RecursiveBinarySearchTree();

        myBST.insert(2);
        myBST.insert(1);
        myBST.insert(3);

        System.out.println( "Root: " + myBST.getRoot().value );
        System.out.println( "Root->Left: " + myBST.getRoot().left.value );
        System.out.println( "Root->Right: " + myBST.getRoot().right.value );


        myBST.deleteNode(2);




        System.out.println( "\nRoot: " + myBST.getRoot().value );
        System.out.println( "Root->Left: " + myBST.getRoot().left.value );
        System.out.println( "Root->Right: " + myBST.getRoot().right );


    }

}
