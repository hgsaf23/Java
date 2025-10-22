
//哈希配合链式线性表

public class demo15<E> {
    private final int tablesize = 10;
    private final Node<E>[] table = new Node[tablesize];

    public demo15() {
        for (int i = 0;i < tablesize;i++) {
            table[i] = new Node<>(null);
        }
    }

    public void insert(E element) {
        int index = hash(element);
        Node<E> prev = table[index];
        while (prev.next != null) {
            prev = prev.next;
        }
        prev.next = new Node<>(element);
    }

    public boolean contains(E element) {
        int index = hash(element);
        Node<E> node = table[index].next;
        while (node != null) {
            if (node.element == element) {
                return true;
            }
            node = node.next;
        }
        return false;
    }

    private int hash(Object object) {
        int hashcode = object.hashCode();
        return hashcode % tablesize;
    }

    private static class Node<E> {
        private final E element;
        private Node<E> next;

        private Node(E element){
            this.element = element;
        }
    }
}
