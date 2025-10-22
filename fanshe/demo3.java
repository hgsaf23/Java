package fanshe;

import java.lang.reflect.Constructor;

public class demo3 {
    static class Student{
        String name;
        public Student(String name){
            this.name = name;
        }

        public void text(){
            System.out.println("hello world  " + name);
        }
    }

    public static void main(String[] args) throws Exception{
        Class<Student> demo1 = Student.class;
        Constructor<Student> demo2 = demo1.getConstructor(String.class);
        Student student = demo2.newInstance("donk");
        student.text();
    }
}
