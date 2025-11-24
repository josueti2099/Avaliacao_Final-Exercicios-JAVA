import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class KListMerger {

    public static List<Integer> mergeKSortedLists(List<List<Integer>> lists) {

        List<Integer> result = new ArrayList<>();

        PriorityQueue<Node> minHeap = new PriorityQueue<>();

        for (int i = 0; i < lists.size(); i++) {
            List<Integer> currentList = lists.get(i);
            if (!currentList.isEmpty()) {
                minHeap.add(new Node(currentList.get(0), i, 0));
            }
        }

        while (!minHeap.isEmpty()) {
            Node smallest = minHeap.poll();

            result.add(smallest.value);

            int nextListIndex = smallest.listIndex;
            int nextElementIndex = smallest.elementIndex + 1;

            List<Integer> currentList = lists.get(nextListIndex);

            if (nextElementIndex < currentList.size()) {
                minHeap.add(new Node(currentList.get(nextElementIndex), nextListIndex, nextElementIndex));
            }
        }

        return result;
    }

    // Método principal para teste
    public static void main(String[] args) {
        List<List<Integer>> inputLists = new ArrayList<>();
        inputLists.add(List.of(1, 4, 5, 8));
        inputLists.add(List.of(1, 3, 4));
        inputLists.add(List.of(2, 6, 7, 9));

        System.out.println("Listas de Entrada (K=3):");
        for (List<Integer> list : inputLists) {
            System.out.println("  " + list);
        }

        List<Integer> mergedList = mergeKSortedLists(inputLists);

        System.out.println("\nLista Mesclada e Ordenada (N=" + mergedList.size() + "):");
        System.out.println("  " + mergedList);
    }
}

