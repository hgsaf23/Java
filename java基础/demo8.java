
//泛类练习

public class demo8 {
    public static void main(String[] args) {
        GenericBox<String> demo = new GenericBox<>("Hello World");
        System.out.println(demo);
    }
}

class GenericBox<T> {
    private T context;

    public GenericBox(T context) {
        this.context = context;
    }

    public void setContext(T context) {
        this.context = context;
    }

    public T getContext() {
        return context;
    }
}
