
//正常链

public class link<E>{
// 头节点
     Node<E> head;
// 链表长度
private int size;
//节点内部类
    public static class Node<E> {
        // 节点数据
        E element;
        // 指向下一个节点的引用
        Node<E> next;

        public Node(E element) {
            this.element = element;
        }
    }
// 构造函数
    public  link() {
        size = 0;
    }
// 1. 在链表末尾添加元素
    public void add(E element) {
        Node<E> demo = new Node<E>(element);

        if(head == null) {
            head = demo;
        } else {
            Node<E> demo2 = head;
            while(demo2.next != null) {
                demo2 = demo2.next;
            }
            demo2.next = demo;
        }
        size++;
    }
// 2. 在指定位置插入元素

    public void add(E element, int index) {
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        Node<E> demo1 = new Node<>(element);
        if(index == 0) {
            demo1.next = head;
            head = demo1;
        } else {
            Node<E> demo = head;
            for(int i = 0;i < index - 1; i++) {
                demo = demo.next;
            }
            demo1.next = demo.next;
            demo.next = demo1;
        }
        size++;
    }
// 3. 获取指定位置的元素
    public E get(int index){
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        Node<E> current = head;
        for(int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.element;
    }
// 4. 删除指定位置的元素
    public E remove(int index) {
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        E removeele;
        if(index == 0) {
            removeele = head.element;
            head = head.next;
        } else {
            Node<E> current = head;
            for(int i = 0;i < index - 1; i++) {
                current = current.next;
            }
            removeele = current.next.element;
            current.next = current.next.next;
        }
        size--;
        return removeele;
    }
// 7. 获取链表长度
    public int getsize() {
        return size;
    }
// 8. 判断链表是否为空
    public boolean isEmply(){
        return size == 0;
    }
// 10. 转换为字符串显示
    public String toString() {
        if(size == 0) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        Node<E> current = head;

        while(current != null) {
            sb.append(current.element);
            if (current.next != null) {
                sb.append(",");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
// 测试方法
    public static void main(String[] args) {
        link<String> link = new link<>();
        link.add("A");
        link.add("C");
        link.add("D");
        System.out.println(link);

        link.add("B", 1);
        System.out.println(link);

        System.out.println("获取数据"+link.get(2));

        System.out.println("数据总长度"+link.getsize());

        link.remove(3);
        System.out.println(link);

        System.out.println("列表是空的么"+link.isEmply());
    }
    // 测试添加功能
    // 测试插入功能
    // 测试获取功能
    // 测试删除功能
    // 测试其他功能


}
