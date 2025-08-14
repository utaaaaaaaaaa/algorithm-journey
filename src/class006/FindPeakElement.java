package class006;

public class FindPeakElement {

    //二分查找山峰元素（找到即可）
    public static int findPeakElement(int[] arr) {
        if(arr.length<=1 || arr[0] > arr[1]){
            return 0;
        }
        if(arr[arr.length-1] > arr[arr.length-2]){
            return arr.length-1;
        }
        int l = 1, r = arr.length-2, mid = 0;
        while(l<=r){
            mid = (l+r)/2;
            if(arr[mid] < arr[mid-1]){
                r = mid - 1;
            }else if(arr[mid] < arr[mid+1]){
                l = mid + 1;
            }else {
                return mid;
            }
        }
        return mid;
    }

}
