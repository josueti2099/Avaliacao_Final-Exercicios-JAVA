public class HeapValidator {

    public static boolean isMinHeap(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return true;
        }

        int n = arr.length;

        int lastParentIndex = (n / 2) - 1;

        for (int i = 0; i <= lastParentIndex; i++) {

            int parentValue = arr[i];

            int leftChildIndex = 2 * i + 1;

            if (arr[leftChildIndex] < parentValue) {
                return false;
            }

            int rightChildIndex = 2 * i + 2;

            if (rightChildIndex < n) {
                if (arr[rightChildIndex] < parentValue) {
                    return false;
                }
            }
        }

        return true;
    }


    public static void main(String[] args) {
        int[] validHeap = {10, 20, 30, 40, 50, 60, 70};
        System.out.println("Array {10, 20, 30, 40, 50, 60, 70} é Min-Heap? " + isMinHeap(validHeap)); // Esperado: true

        int[] invalidHeap1 = {30, 40, 35, 80, 50};
        System.out.println("Array {30, 40, 35, 80, 50} é Min-Heap? " + isMinHeap(invalidHeap1)); // Esperado: true (Correto, 30 < 35 e 30 < 40)

        int[] invalidHeap2 = {40, 5, 30, 80, 50};
        System.out.println("Array {40, 5, 30, 80, 50} é Min-Heap? " + isMinHeap(invalidHeap2)); // Esperado: false (40 > 5)
        
        int[] invalidHeap3 = {10, 20, 30, 50, 35, 60, 70};
        System.out.println("Array {10, 20, 30, 50, 35, 60, 70} é Min-Heap? " + isMinHeap(invalidHeap3)); // Esperado: false (35 < 50)
    }
}