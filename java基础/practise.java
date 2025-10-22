public  class practise<E> {
    class Node {
        E element;
        Node next;

        public Node(E element) {
            this.element = element;
        }
    }

    Node head;
    int size;

    public practise() {
        head = null;
        size = 0;
    }

    public void add(E element) {
        Node demo1 = new Node(element);
        if (head == null) {
            head = demo1;
        } else {
            Node demo2 = head;
            while (demo2.next != null) {
                demo2 = demo2.next;
            }
            demo2.next = demo1;
        }
        size++;
    }

    public void add(E element, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        Node demo1 = new Node(element);
        Node demo2 = head;
        if (index == 0) {
            demo1.next = head;
            head = demo1;
        } else {
            for (int i = 0; i < index-1;i++) {
                demo2 = demo2.next;
            }
            demo1.next = demo2.next;
            demo2.next = demo1;
        }
        size++;
    }

    public E remove(int index) {
        Node demo1 = head;
        E removee;
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        if (index == 0) {
            removee = head.element;
            head = head.next;
        } else {
            for (int i = 0; i < index - 1; i++) {
                demo1 = demo1.next;
            }
            Node demo2 = demo1.next;
            demo1.next = demo2.next;
            demo2.next = null;
            removee = demo2.element;
        }
        size--;
        return removee;
    }
}
