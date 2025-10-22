

//链式线性表练习



public class demo10<E> {
    private final Node<E> head = new Node<>(null);
    private int size = 0;

    private static class Node<E> {
        E element;
        Node<E> next;
        public Node(E element) {
            this.element = element;
        }
    }

    public void add(E element ,int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        Node<E> prev = head;
        for (int i = 0; i < index; i++) {
            prev = prev.next;
        }

        Node<E> demo = new Node<>(element);
        demo.next =prev.next;
        prev.next = demo;
        size++;
    }

    public E remove(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        Node<E> prev = head;
        for (int i = 0; i < index; i++) {
            prev = prev.next;
        }
        E e = prev.element;
        prev.next = prev.next.next;
        size--;
        return e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<E> node = head.next;
        while (node != null) {
            sb.append(node.element).append(" ");
            node = node.next;
        }
        return sb.toString();
    }

    public E get(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        Node<E> node = head.next;
        while (index-- >= 0) {
            node = node.next;
        }
        return node.element;
    }

    public int size(){
        return size;
    }

    public static void main(String[] args) {
        demo10<Integer> list = new demo10<>();
        list.add(10, 0);
        System.out.println(list);

    }
}




