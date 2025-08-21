package class03;

import java.util.Arrays;

/**
 * @author admin
 * @version 1.0
 * @date 2025/8/7 16:41
 * @description: 二分查找
 */
public class Code01_BSExist {
    //arr保证有序
    public static boolean find(int[] arr, int num) {
        if (arr == null || arr.length < 2) {
            return false;
        }
        int left = 0;
        int right = arr.length - 1;
        // arr[o...N-1] num arr[left...right] num
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == num) {
                return true;
            } else if (arr[mid] < num) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;

    }

    //对数器找num
    public static boolean test(int[] sortedArr,int num){
        for(int cur : sortedArr){
            if(cur == num){
                return true;
            }
        }
        return false;
    }


    public static int[] generateRandomArray(int maxSize,int maxValue){
        int[] arr = new int[(int) ((maxSize+1) * Math.random())];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int)((maxValue + 1)*Math.random()) - (int) (maxValue * Math.random());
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
        int[] arr1 = {1,2,2,3,5,8,10,11};
        int num = 5;
        boolean b = find(arr1, num);
        System.out.println(b);


        int testTime = 500000;
        int maxSize = 10;
        int maxValue = 100;
        boolean succeed = true;
        for (int i = 0; i < testTime; i++) {
            int [] arr = generateRandomArray(maxSize,maxValue);
            Arrays.sort(arr);
            int value = (int) ((maxValue + 1) * Math.random()) - (int) (maxValue * Math.random());
            if(test(arr,value)!= find(arr,value)){
                System.out.println(test(arr,value));
                System.out.println(find(arr,value));
                System.out.println("出错了！");
                succeed  = false;
                break;
            }
        }
        System.out.println(succeed ? "Nice!" : "Fucking fucked!");


    }
}

