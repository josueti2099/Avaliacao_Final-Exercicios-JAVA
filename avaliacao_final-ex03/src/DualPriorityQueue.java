import java.util.PriorityQueue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DualPriorityQueue {

    private final PriorityQueue<Integer> minHeap;

    private final PriorityQueue<Integer> maxHeap;

    private final Map<Integer, Integer> removedElements;

    private int size;

    public DualPriorityQueue() {

        minHeap = new PriorityQueue<>();

        maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        removedElements = new HashMap<>();
        size = 0;
    }

    public void insert(int value) {

        minHeap.offer(value);
        maxHeap.offer(value);
        size++;
    }

    private void cleanMaxHeap() {

        while (!maxHeap.isEmpty() && removedElements.containsKey(maxHeap.peek())) {
            int top = maxHeap.poll();


            removedElements.put(top, removedElements.get(top) - 1);
            if (removedElements.get(top) == 0) {
                removedElements.remove(top);
            }
        }
    }

    private void cleanMinHeap() {
        while (!minHeap.isEmpty() && removedElements.containsKey(minHeap.peek())) {
            int top = minHeap.poll(); // Remove o topo do Min-Heap

            removedElements.put(top, removedElements.get(top) - 1);

            if (removedElements.get(top) == 0) {
                removedElements.remove(top);
            }
        }
    }

    public Integer getMax() {
        if (size == 0) return null;
        cleanMaxHeap();
        return maxHeap.peek();
    }

    public Integer getMin() {
        if (size == 0) return null;
        cleanMinHeap();
        return minHeap.peek();
    }

    public Integer removeMax() {
        if (size == 0) return null;

        cleanMaxHeap();

        int maxVal = maxHeap.poll();

        removedElements.put(maxVal, removedElements.getOrDefault(maxVal, 0) + 1);

        size--;
        return maxVal;
    }

    public Integer removeMin() {
        if (size == 0) return null;

        cleanMinHeap();

        int minVal = minHeap.poll();

        removedElements.put(minVal, removedElements.getOrDefault(minVal, 0) + 1);

        size--;
        return minVal;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public static void main(String[] args) {
        DualPriorityQueue dpq = new DualPriorityQueue();

        System.out.println("--- Inserindo Elementos ---");
        dpq.insert(10);
        dpq.insert(50);
        dpq.insert(20);
        dpq.insert(5);
        dpq.insert(30);

        System.out.println("Elementos inseridos: [10, 50, 20, 5, 30]");
        System.out.println("Tamanho atual: " + dpq.size());

        System.out.println("\n--- Consultando Max e Min ---");
        System.out.println("Máximo: " + dpq.getMax()); // Deve ser 50
        System.out.println("Mínimo: " + dpq.getMin()); // Deve ser 5

        System.out.println("\n--- Removendo Elementos ---");
        System.out.println("Removendo Mínimo: " + dpq.removeMin()); // Remove 5
        System.out.println("Removendo Máximo: " + dpq.removeMax()); // Remove 50

        System.out.println("Tamanho após remoções: " + dpq.size()); // Deve ser 3

        System.out.println("\n--- Consultando Novamente ---");
        System.out.println("Novo Máximo: " + dpq.getMax()); // Deve ser 30
        System.out.println("Novo Mínimo: " + dpq.getMin()); // Deve ser 10

        System.out.println("\n--- Removendo o restante ---");
        System.out.println("Removendo Mínimo: " + dpq.removeMin()); // Remove 10
        System.out.println("Removendo Máximo: " + dpq.removeMax()); // Remove 30

        System.out.println("Tamanho final: " + dpq.size()); // Deve ser 1 (o 20)
        System.out.println("Último elemento (Min): " + dpq.getMin()); // Deve ser 20
        System.out.println("Removendo o último: " + dpq.removeMax()); // Remove 20

        System.out.println("Fila vazia? " + dpq.isEmpty()); // Deve ser true
    }
}