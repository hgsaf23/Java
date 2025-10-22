/*

package Stream;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.stream.Stream;

public class Employee {
    private String name;
    private int age;
    private String department;
    private int salary;

    public Employee(String name, int age, String department, int salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("Employee{name = '%s', age = %d, department = %s, salary = %d}", name,age,department,salary);
    }

    public static void main(String[] args) {
        Path path = Paths.get("Stream/employees.txt");

        try {
            List<String> lines = Files.readAllLines(path);

            lines.stream()
                    .filter(line -> line.contains(""))
                    .forEach(System.out::println);

            lines.forEach(System.out::println);

            lines.stream()
                    .map(line -> new Employee(line))

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
*/