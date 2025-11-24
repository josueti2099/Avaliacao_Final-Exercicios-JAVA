import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Collections;

public class KthLargestFinder {

    public static List<Integer> findKthLargest(int[] arr, int k) {
        if (k <= 0 || k > arr.length) {
            return new ArrayList<>();
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : arr) {
            if (minHeap.size() < k) {

                minHeap.add(num);
            } else if (num > minHeap.peek()) {
                minHeap.poll();
                minHeap.add(num);
            }

        }


        return new ArrayList<>(minHeap);
    }

    // Método principal para teste
    public static void main(String[] args) {
        int[] data = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
        int k = 4;

        List<Integer> result = findKthLargest(data, k);

        System.out.println("Array de Entrada: " + java.util.Arrays.toString(data));
        System.out.println("Valor de K: " + k);
        System.out.println("Os " + k + " Maiores Elementos são: " + result);


    }
}