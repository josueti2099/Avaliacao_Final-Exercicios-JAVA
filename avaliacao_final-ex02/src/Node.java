class Node implements Comparable<Node> {
    int value;
    int listIndex;
    int elementIndex;

    public Node(int value, int listIndex, int elementIndex) {
        this.value = value;
        this.listIndex = listIndex;
        this.elementIndex = elementIndex;
    }


    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.value, other.value);
    }
}