

//二分搜索练习


public class demo4 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int target = 6;

        int left = 0;
        int right = arr.length-1;
        int result = -1;

        while (left <= right) {
            int mid = (left + right)/2;
            if (arr[mid] == target) {
                result = mid;
                break;
            } else if(arr[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(result);
    }
}
