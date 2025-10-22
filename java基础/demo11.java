package JavaSE;
//链式线性表的分支————栈

import java.util.NoSuchElementException;

public class demo11 {
    public class demo<T> {
        private final Node<T> head = new Node<>(null);

        private  class Node<T> {
            T element;
            Node<T> next;

            public Node(T element) {
                this.element = element;
            }
        }

        public void push(T element) {
            Node<T> node = new Node<>(element);
            node.next = head.next;
            head.next = node;
        }

        public T pop() {
            if (head.next == null) {
                throw new NoSuchElementException();
            }
            T e = head.next.element;
            head.next = head.next.next;
            return e;
        }

    }
}
