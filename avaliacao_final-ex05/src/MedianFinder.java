import java.util.PriorityQueue;
import java.util.Collections;

public class MedianFinder {

    private final PriorityQueue<Integer> maxHeapLowerHalf;

    private final PriorityQueue<Integer> minHeapUpperHalf;

    public MedianFinder() {
        minHeapUpperHalf = new PriorityQueue<>();

        maxHeapLowerHalf = new PriorityQueue<>(Collections.reverseOrder());
    }

    public void addNum(int num) {

        if (maxHeapLowerHalf.isEmpty() || num <= maxHeapLowerHalf.peek()) {
            maxHeapLowerHalf.offer(num);
        } else {
            minHeapUpperHalf.offer(num);
        }

        if (maxHeapLowerHalf.size() > minHeapUpperHalf.size() + 1) {
            minHeapUpperHalf.offer(maxHeapLowerHalf.poll());
        }
        else if (minHeapUpperHalf.size() > maxHeapLowerHalf.size()) {

            maxHeapLowerHalf.offer(minHeapUpperHalf.poll());
        }

    }

    public double findMedian() {

        if (maxHeapLowerHalf.size() > minHeapUpperHalf.size()) {
            return maxHeapLowerHalf.peek();
        }

        else if (maxHeapLowerHalf.size() == minHeapUpperHalf.size() && !maxHeapLowerHalf.isEmpty()) {
            return (maxHeapLowerHalf.peek() + minHeapUpperHalf.peek()) / 2.0;
        }

        return 0.0;
    }
    
    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();

        mf.addNum(10); // [10]
        System.out.println("Adicionado 10. Mediana: " + mf.findMedian()); // 10.0 (Odd)

        mf.addNum(20); // [10, 20]
        System.out.println("Adicionado 20. Mediana: " + mf.findMedian()); // (10+20)/2 = 15.0 (Even)

        mf.addNum(5); // [5, 10, 20]
        System.out.println("Adicionado 5. Mediana: " + mf.findMedian()); // 10.0 (Odd)

        mf.addNum(35); // [5, 10, 20, 35]
        System.out.println("Adicionado 35. Mediana: " + mf.findMedian()); // (10+20)/2 = 15.0 (Even)

        mf.addNum(8); // [5, 8, 10, 20, 35]
        System.out.println("Adicionado 8. Mediana: " + mf.findMedian()); // 10.0 (Odd)
    }
}