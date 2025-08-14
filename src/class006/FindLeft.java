package class006;

import java.util.Arrays;
import java.util.regex.Pattern;

public class FindLeft {

    public static void main(String[] args) {
        int N = 100;
        int V = 1000;
        int testTimes = 5000;
        System.out.println("测试开始");
        for (int i = 0; i < testTimes; i++) {
            int n = (int) (Math.random() * N);
            int[] arr = randomArray(n, V);
            Arrays.sort(arr);
            int num = (int)(Math.random() * V);
            if (right(arr,num) != findLeft(arr,num)){
                System.out.println("出错了");
            }
        }
        System.out.println("测试结束");
    }

    public static int[] randomArray(int n, int v) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (int) (Math.random() * v) + 1;
        }
        return arr;
    }

    public static int right(int[] arr, int n) {
        if (arr == null || arr.length == 0) return -1;
        if (arr[0] >= n) return 0;
        for (int i = 1; i < arr.length; i++){
            if (arr[i-1] < n && arr[i] >= n){
                return i;
            }
        }
        return -1;
    }

    //找>=target最左边的数
    public static int findLeft(int[] arr, int target) {
        int l = 0, r = arr.length - 1, mid = 0;
        int ans = -1;
        while (l <= r) {
            mid = (l + r) / 2;
            if (arr[mid] >= target){
                ans = mid;
                r = mid - 1;
            }else {
                l = mid + 1;
            }
        }
        return ans;
    }

}
