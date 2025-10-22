package Thread;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class demo8 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,4,5,6,8,7,9));
        int[] arr = new int[]{1, 4, 5, 2, 9, 3, 6, 0};
        list
                .parallelStream()
                .forEach(i -> System.out.println(i));
        Arrays.parallelSort(arr);
    }
}
