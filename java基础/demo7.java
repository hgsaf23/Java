
//个人认为，前期最难的题目
//汉诺塔游戏


public class demo7 {
    public static void main(String[] args) {
        hannuota('A', 'B', 'C', 3);
    }

    public static void hannuota(char a, char b, char c, int n) {
        if (n == 1) {
            System.out.println(a + "-->" + c);
        } else {
            hannuota(a, c, b, n - 1);
            System.out.println(a + "-->" + c);
            hannuota(b, a ,c, n - 1);
        }
    }
}
