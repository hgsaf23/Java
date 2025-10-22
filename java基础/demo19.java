//中级练习集合————找第一个不重复的字符
import java.util.*;

public class demo19 {
    public static int first(String s) {
        Map<Character, Integer> num = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            num.put(c, num.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (num.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println(first("leetcode"));
    }
}
