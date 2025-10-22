package JavaSE;
//线性表：列队

import java.util.NoSuchElementException;

public class demo12 {
    public class linkedqueue<E> {
        private final Node<E> head = new Node<>(null);

        public void offer(E element) {
            Node<E> last = head;
            while (last.next != null) {
                last = last.next;
            }
            last.next = new Node<>(element);
        }

        public E poll(){
            if (head.next == null) {
                throw new NoSuchElementException("空列表");
            }
            E e = head.next.element;
            head.next = head.next.next;
            return e;
        }

        private class Node<E> {
            E element;
            Node <E> next;

            public Node(E element) {
                this.element = element;
            }
        }
    }

    public static void main(String[] args) {
        demo12 demo12 = new demo12();
        demo12.linkedqueue<String> queue = new demo12().new linkedqueue<>();

        queue.offer("a");
        queue.offer("b");
        queue.offer("c");
        System.out.println(queue.poll());
    }
}


