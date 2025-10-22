public class fanzhuanlink<E> {
    private Node<E> head;
    private int size;

    // 节点类
    private static class Node<E> {
        E element;
        Node<E> next;

        Node(E element) {
            this.element = element;
            this.next = null;
        }
    }

    public fanzhuanlink() {
        head = null;
        size = 0;
    }

    // 添加元素到末尾
    public void add(E element) {
        Node<E> newNode = new Node<>(element);

        if (head == null) {
            head = newNode;
        } else {
            Node<E> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // 方法1：迭代方式反转链表
    public void reverseIterative() {
        Node<E> prev = null;
        Node<E> current = head;
        Node<E> next = null;

        while (current != null) {
            next = current.next;    // 保存下一个节点
            current.next = prev;    // 反转指针
            prev = current;         // 前移prev
            current = next;         // 前移current
        }

        head = prev;  // 更新头节点
    }

    // 方法2：递归方式反转链表
    public void reverseRecursive() {
        head = reverseRecursive(head);
    }

    private Node<E> reverseRecursive(Node<E> node) {
        // 递归基：空链表或只有一个节点
        if (node == null || node.next == null) {
            return node;
        }

        // 递归反转剩余部分
        Node<E> newHead = reverseRecursive(node.next);

        // 反转当前节点
        node.next.next = node;  // 让下一个节点指向当前节点
        node.next = null;       // 断开当前节点的原指向

        return newHead;
    }

    // 方法3：使用栈反转链表
    public void reverseWithStack() {
        if (head == null || head.next == null) return;

        java.util.Stack<Node<E>> stack = new java.util.Stack<>();
        Node<E> current = head;

        // 将所有节点压入栈
        while (current != null) {
            stack.push(current);
            current = current.next;
        }

        // 弹出栈中的节点构建反转后的链表
        head = stack.pop();
        current = head;

        while (!stack.isEmpty()) {
            current.next = stack.pop();
            current = current.next;
        }
        current.next = null;  // 最后一个节点的next设为null
    }

    // 打印链表
    public void printList() {
        Node<E> current = head;
        while (current != null) {
            System.out.print(current.element + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // 获取链表字符串表示
    @Override
    public String toString() {
        if (head == null) return "null";

        StringBuilder sb = new StringBuilder();
        Node<E> current = head;

        while (current != null) {
            sb.append(current.element);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        return sb.toString();
    }

    // 测试方法
    public static void main(String[] args) {
        fanzhuanlink<Integer> list = new fanzhuanlink<>();

        // 构建链表: 1 -> 2 -> 3 -> 4 -> 5
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("原始链表:");
        list.printList();  // 1 -> 2 -> 3 -> 4 -> 5 -> null

        // 测试迭代反转
        list.reverseIterative();
        System.out.println("迭代反转后:");
        list.printList();  // 5 -> 4 -> 3 -> 2 -> 1 -> null

        // 测试递归反转
        list.reverseRecursive();
        System.out.println("递归反转后:");
        list.printList();  // 1 -> 2 -> 3 -> 4 -> 5 -> null

        // 测试栈反转
        list.reverseWithStack();
        System.out.println("栈反转后:");
        list.printList();  // 5 -> 4 -> 3 -> 2 -> 1 -> null
    }
}
