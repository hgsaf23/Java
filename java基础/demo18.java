//练习3————交集并集差集
import java.util.*;

public class demo18 {
    public static void main(String[] args) {
        List<Integer> demo1 = Arrays.asList(1,2,3,4,5);
        List<Integer> demo2 = Arrays.asList(4,5,6,7,8);

        Set<Integer> demo3 = new HashSet<>(demo1);
        demo3.retainAll(demo2);
        System.out.println(demo3);

        Set<Integer> demo4 = new HashSet<>(demo1);
        demo4.addAll(demo2);
        System.out.println(demo4);

        Set<Integer> demo5 = new HashSet<>(demo1);
        demo5.removeAll(demo2);
        System.out.println(demo5);
    }
}
