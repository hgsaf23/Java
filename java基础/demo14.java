

//哈希表简单练习

public class demo14<E> {
    private final int tablesize = 10;
    private final Object[] table = new Object[tablesize];

    public void insert(E e) {
        int index = hash(e);
        table[index] = e;
    }

    public boolean contains(E element) {
        int index = hash(element);
        return table[index] == element;
    }

    private int hash(Object object) {
        int hashcode = object.hashCode();
        return hashcode % tablesize;
    }

    public static void main(String[] args) {
        demo14<String> demo14 = new demo14<>();
        demo14.insert("hello");
    }
}