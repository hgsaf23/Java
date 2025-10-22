

//集合练习1————set


import java.util.*;

public class demo16 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList(
            "apple", "banana", "apple", "orange", "banana", "apple",
            "grape", "orange", "apple", "banana", "peach", "grape",
            "apple", "banana", "orange", "apple", "mango", "banana",
            "apple", "pear", "orange", "banana", "apple", "grape",
            "apple", "banana", "apple", "orange", "kiwi", "banana",
            "apple", "grape", "orange", "apple", "banana", "pineapple",
            "apple", "banana", "orange", "apple", "watermelon", "banana",
            "apple", "grape", "orange", "apple", "banana", "strawberry",
            "apple", "banana", "orange", "apple", "blueberry", "banana"
        );

        System.out.println("去重排序"+quchongpaixu(list));

        System.out.println("去重不排序"+quchongbupaixu(list));
    }

    public static List<String> quchongpaixu(List<String> demo) {
        if (demo == null || demo.isEmpty()) {
            throw new IllegalArgumentException("代码不能为空");
        }

        Set<String> set = new TreeSet<>(demo);
        return new ArrayList<>(set);
    }

    public static List<String> quchongbupaixu(List<String> demo) {
        if (demo == null || demo.isEmpty()) {
            throw new IllegalArgumentException("代码不能为空");
        }

        Set<String> set = new LinkedHashSet<>(demo);
        return new ArrayList<>(set);
    }
}
