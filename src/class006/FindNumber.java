package class006;

import java.util.Arrays;

public class FindNumber {

    // 为了验证
    public static void main(String[] args) {
        int N = 100;
        int V = 1000;
        int testTime = 500000;
        System.out.println("测试开始");
        for (int i = 0; i < testTime; i++) {
            int n = (int) (Math.random() * N);
            int[] arr = randomArray(n, V);
            Arrays.sort(arr);
            int num = (int) (Math.random() * V);
            if (right(arr, num) != findNumber(arr, num)) {
                System.out.println("出错了!");
            }
        }
        System.out.println("测试结束");
    }

    // 为了验证
    public static int[] randomArray(int n, int v) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (int) (Math.random() * v) + 1;
        }
        return arr;
    }

    // 为了验证
    // 保证arr有序，才能用这个方法
    public static boolean right(int[] sortedArr, int num) {
        for (int cur : sortedArr) {
            if (cur == num) {
                return true;
            }
        }
        return false;
    }

    public static boolean findNumber(int[] arr, int num) {
        int l = 0, r = arr.length-1;
        int mid = l + r >> 1;
        while (l <= r) {
            if (arr[mid] == num) {
                return true;
            }else if (arr[mid] < num) {
                l = mid + 1;
            }else {
                r = mid - 1;
            }
            mid = l + r >> 1;
        }
        return false;
    }

}
