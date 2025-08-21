package class03;

import java.util.Arrays;

/**
 * @author ccy
 * @version 1.0
 * @date 2025/8/8 18:36
 * @description: TODO
 * 找到最右的值
 */
public class Code03_BSNearRight {


    //在arr上，找满足<= value的最右位置 arr有序,没有找到返回-1
    public static int mostRightLessNum(int[] arr,int num) {
        if(arr == null || arr.length == 0){
            return -1;
        }
        int L = 0;
        int R = arr.length - 1;
        int ans = -1;
        while(L<= R){
            int mid = (L+R) /2;
            if(arr[mid] <= num){
                ans = mid;
                L = mid + 1;
            }else{
                R= mid - 1;

            }
        }
        return ans;
    }
    public static int test(int[] arr,int value){
        int ans  = -1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] <= value){
                ans = i;// ✅ 不要直接返回，记录下来，继续往右找
            }
        }
        return ans;
    }
    public static int[] generateRandomArray(int maxSize,int maxValue){
        int[] arr = new int[(int) ((maxSize + 1) * Math.random())];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int) ((maxValue +1) * Math.random()) - (int) (maxValue*Math.random());
        }
        return arr;
    }

    public static void printArray(int[]arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");

        }
        System.out.println();
    }

    public static void main(String[] args) {
        int testTime = 500000;
        int maxSize = 10;
        int maxValue = 100;
        boolean succeed = true;
        for (int i = 0; i < testTime; i++) {
            int [] arr = generateRandomArray(maxSize,maxValue);
            Arrays.sort(arr);
            int value = (int) ((maxValue + 1) * Math.random()) - (int) (maxValue * Math.random());
            if(test(arr,value)!= mostRightLessNum(arr,value)){
                printArray(arr);
                System.out.println(value);
                System.out.println(test(arr,value));
                System.out.println(mostRightLessNum(arr,value));
                System.out.println("出错了！");
                succeed  = false;
                break;
            }
        }
        System.out.println(succeed ? "Nice!" : "Fucking fucked!");
    }
}
