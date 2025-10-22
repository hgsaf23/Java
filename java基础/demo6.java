
//回文数判断
import java.util.Scanner;

public class demo6 {
    public static void main(String[] args) {
        System.out.println(text());
    }

    public static boolean text() {
        Scanner shuru = new Scanner(System.in);
        String text = shuru.nextLine();
        char[] chars = text.toCharArray();

        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            if (chars[left] != chars[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

