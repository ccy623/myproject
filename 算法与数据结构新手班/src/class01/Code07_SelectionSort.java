package class01;


/**
 * Description:学习
 *
 * @author 敲代码
 * @Create 2025/8/4 15:43
 * @Version 1.0
 * 选择排序
 */
public class Code07_SelectionSort {

    public static void selectSort(int[] arr) {
        //1 先设置边界条件  为空或者只有一个数那不需要排序
        if (arr == null || arr.length < 2) {
            //结束循环
            return;
        }

        int N = arr.length;
        //0 ~ n-1;
        //1 ~ n-1;
        //2 ~ n-1;
        for (int i = 0; i < N; i++) {
            //0 ~ n-1;
            //1 ~ n-1;
            //2 ~ n-1;
            //i ~ n-1
            int minValueIndex = i;
            for (int j = i + 1; j < N; j++) {
                //找最小的下标
                minValueIndex = arr[j] < arr[minValueIndex] ? j : minValueIndex;
            }
            //交换数
            swap(arr,i,minValueIndex);
        }
    }

    public static void swap(int[] arr,int i, int j){
        int  temp = arr[j];
            arr[ j ] = arr[i];
            arr[i] = temp;
    }


    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    public static void main(String[] args) {
        int[] arr = {7, 1, 3, 5, 1, 6, 8, 1, 3, 5, 7, 5, 6};
        printArray(arr);
        selectSort(arr);
        printArray(arr);
    }

}
