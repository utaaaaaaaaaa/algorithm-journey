package class006;

import java.util.Arrays;

public class FindRight {

    public static void main(String[] args) {
        int N = 100000;
        int V = 1000;
        int testTimes = 50;
        System.out.println("测试开始");
        for (int i = 0; i < testTimes; i++) {
            int n = (int) (Math.random() * N);
            int[] arr = randomArray(n, V);
            Arrays.sort(arr);
            int num = (int)(Math.random() * V);
            if (right(arr,num) != findRight(arr,num)){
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
        long start = System.nanoTime();
        if (arr == null || arr.length == 0) return -1;
        if (arr[arr.length - 1] <= n) return arr.length - 1;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] <= n && arr[i + 1] > n) {
                long end = System.nanoTime();
                System.out.printf("暴力查找耗时：%d ns\n", end - start);
                return i;
            }
        }
        return -1;
    }

    public static int findRight(int[] arr, int n) {
        long start = System.nanoTime();
        int l = 0, r = arr.length - 1, m = 0;
        int ans = -1;
        while (l <= r) {
            m = (l + r) / 2;
            if (arr[m] <= n){
                ans = m;
                l = m + 1;
            }else {
                r = m - 1;
            }
        }
        long end = System.nanoTime();
        System.out.printf("二分查找耗时：%d ns\n", end - start);
        return ans;
    }

}
