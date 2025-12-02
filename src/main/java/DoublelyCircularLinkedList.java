class CircularDoublyLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private Node<T> current; // <-- points to "where we are"

    // Add node
    public void add(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = node;
            tail = node;
            node.next = node;
            node.prev = node;
        } else {
            tail.next = node;
            node.prev = tail;
            node.next = head;
            head.prev = node;
            tail = node;
        }

        if (current == null) {
            current = head; // initialize current pointer
        }
    }

    // Move forward
    public void moveNext() {
        if (current != null) current = current.next;
    }

    // Move backward
    public void movePrev() {
        if (current != null) current = current.prev;
    }

    // Print current
    public void printCurrent() {
        if (current != null)
            System.out.println("Current: " + current.value);
        else
            System.out.println("List is empty");
    }

    public Node<T> getCurrent() {
        return current;
    }
}
