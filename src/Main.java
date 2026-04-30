// #Variant 783
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] data = {12, 11, 13, 5, 6, 7};

        int[] heapData = data.clone();
        new HeapSort().sort(heapData);
        System.out.println("HeapSort: " + Arrays.toString(heapData));


        int[] mergeData = data.clone();
        new MergeSort().sort(mergeData, 0, mergeData.length - 1);
        System.out.println("MergeSort: " + Arrays.toString(mergeData));


        int[] quickData = data.clone();
        new QuickSort().sort(quickData, 0, quickData.length - 1);
        System.out.println("QuickSort: " + Arrays.toString(quickData));


        int[] sortedData = {3, 5, 6, 7, 10, 11, 12, 13, 15};
        BinarySearch bs = new BinarySearch();
        int result = bs.search(sortedData, 11);
        System.out.println("Target 11 found at index: " + result);


        int[] unorganized = {10, 15, 24, 7, 17, 31, 3};
        DandC mm = new DandC();
        DandC.Pair range = mm.findRange(unorganized, 0, unorganized.length - 1);
        System.out.println("Range: " + (range.max - range.min));


        Hashing ht = new Hashing(7);
        for (int k : unorganized) {
            ht.insert(k);
        }
        ht.display();
    }
}