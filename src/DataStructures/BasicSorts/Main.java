package DataStructures.BasicSorts;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] data = {9, 4, 6, 2, 8, 1, 3};
        BasicSorts sorter = new BasicSorts();

        int[] arr1 = data.clone();
        sorter.bubbleSort(arr1);
        System.out.println("Bubble Sort: " + Arrays.toString(arr1));

        int[] arr2 = data.clone();
        sorter.selectionSort(arr2);
        System.out.println("Selection Sort: " + Arrays.toString(arr2));

        int[] arr3 = data.clone();
        sorter.insertionSort(arr3);
        System.out.println("Insertion Sort: " + Arrays.toString(arr3));

        int[] arr4 = data.clone();
        sorter.mergeSort(arr4);
        System.out.println("Merge Sort: " + Arrays.toString(arr4));

        int[] arr5 = data.clone();
        sorter.quickSort(arr5);
        System.out.println("Quick Sort: " + Arrays.toString(arr5));
    }
}
