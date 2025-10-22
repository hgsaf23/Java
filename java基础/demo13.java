
//二叉树配合列队用法

import java.util.NoSuchElementException;

public class demo13<E> {
    public static class Node<E> {
        E element;
        Node<E> next;
        public Node(E element) {
            this.element = element;
        }
    }

    Node<E> head = new Node<>(null);

    public void offer(E element) {
        Node<E> demo = head;
        while (demo.next != null) {
            demo = demo.next;
        }
        demo.next = new Node<>(element);
    }

    public E poll() {
        if (head.next == null) {
            throw new NoSuchElementException();
        }
        E ele = head.next.element;
        head.next = head.next.next;
        return ele;
    }

    public boolean isEmpty(){
        return head.next == null;
    }

    public static class tree<E> {
        E element;
        tree<E> left, right;

        public tree(E element) {
            this.element = element;
        }
    }

    public static void main(String[] args) {
        tree<Character> a = new tree<>('A');
        tree<Character> b = new tree<>('B');
        tree<Character> c = new tree<>('C');
        tree<Character> d = new tree<>('D');
        tree<Character> e = new tree<>('E');

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;

        demo13<tree<Character>> queue = new demo13<>();
        queue.offer(a);
        while (!queue.isEmpty()) {   //如果队列不为空，就一直不断地取出来
            tree<Character> node = queue.poll();   //取一个出来
            System.out.print(node.element);  //打印
            if (node.left != null) queue.offer(node.left);   //如果左右孩子不为空，直接将左右孩子丢进队列
            if (node.right != null) queue.offer(node.right);
        }
    }
}
