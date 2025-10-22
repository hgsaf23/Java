package fanshe;

public class Student {
    private String name;

    private Student(String name) {
        this.name = name;
    }

    public void text() {
        System.out.println("my name is"+name);
    }
}
