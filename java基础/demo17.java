

//集合练习2————map

import java.util.*;

public class demo17 {
    public static void main(String[] args) {
        String text = "Hello donk hello niko Hello simple";
        Map<String, Integer> map = cishu(text);
        System.out.println(map);
    }

    public static Map<String, Integer> cishu(String demo) {
        Map<String, Integer> map = new HashMap<>();

        if (demo == null || demo.isEmpty()) {
            throw new IllegalArgumentException();
        }

        String[] words = demo.split("\\W+");

        for (String word : words) {
            if (!word.isEmpty()) {
                String lowword = word.toLowerCase();

                map.put(lowword, map.getOrDefault(lowword, 0) + 1);
            }
        }

        return map;
    }
}
