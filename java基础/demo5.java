//青蛙跳台问题



public class demo5 {
    public static void main(String[] args) {
        System.out.println(jump(7));
    }

    public static int jump(int n) {
        int[] arr = new int[n + 1];
        arr[0] = 1;
        arr[1] = 1;
        for (int i = 2; i <= n; i++) {
            arr[i] = arr[i - 1] + arr[i - 2];
        }
        return arr[n];
    }

}
