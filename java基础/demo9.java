

//顺序性线性表


public class demo9<T> {
    private int size = 0;
    private int demo = 10;
    private Object[] array = new Object[demo];

    public void add(T message, int index) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }
        array[index] = message;
        size++;
    }

    public T remove(int index) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
        return (T) array[index];
    }

    public T get(int index) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        return (T) array[index];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0;i < size; i++) {
            sb.append(array[i]).append(" ");
        }
        return sb.toString();
    }


    public static void main(String[] args) {
        demo9<String> demo9 = new demo9<>();
        demo9.add("Hello", 0);
        demo9.add("world", 1);
        System.out.println(demo9);
    }
}
