package class02;

/**
 * Description:对数器
 *
 * @author 敲代码
 * @Create 2025/8/6 11:48
 * @Version 1.0
 * 对数器的作用：
 * 对数器是用来调bug,可以不依赖线上的测试，就能自己写出代码
 */
public class Code03_Comp {


    public static void main(String[] args) {
        int maxLen = 50;
        int maxValue = 1000;
        int testTime = 10000;
        for (int i = 0; i < testTime; i++) {
            int[] arr1 = lenRandomValueRandom(maxLen, maxValue);
            //保留一份错误的
            int[] temp = copyArray(arr1);
            selectionSort(arr1);
            if (!isSorted(arr1)) {
                //打印错误的例子
                for (int j = 0; j < temp.length; j++) {
                    System.out.print(temp[j]+" ");
                }
                System.out.println();
                System.out.println("选择排序错了");
                break;
            }

        }
        //int[] arr = {7, 1, 3, 5, 1, 6, 8, 1, 3, 5, 7, 5, 6};
        //printArray(arr);
        //selectionSort(arr);
        //printArray(arr);

    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    //拷贝函数
    public static int[] copyArray(int[] arr) {
        int[] ans = new int[arr.length]; //引用传递，内存是同一份，不能起到排序的作用
        for (int i = 0; i < arr.length; i++) {
            ans[i] = arr[i];
        }
        return ans;
    }

    //验证两个数组是不是一样的值的状况
    //arr1和arr2一定等长 这里保证是等长
    //验证数组是否是有序的
    public static boolean isSorted(int[] arr) {
        if(arr.length < 2){
            return true;
        }
        int max = arr[0];
        for (int i = 1 ; i < arr.length; i++) {
            if (max > arr[i]) {
                return false;
            }
            max = Math.max(max,arr[i]);

        }
        return true;
    }


    public static void insertSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        int N = arr.length;
        for (int end = 1; end < N; end++) {
            for (int pre = end - 1; pre >= 0 && arr[pre] > arr[pre + 1]; pre--) { //0~i做到有序
                swap(arr, pre, pre + 1);
            }
        }

    }

    public static void selectionSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        int N = arr.length;

        for (int i = 0; i < N - 1; i++) {
            int maxValueIndex = i;
            for (int j = i + 1; j < N; j++) {
                if (arr[j] < arr[maxValueIndex]) { //>=
                    maxValueIndex = j;
                }

            }
            swap(arr, i, maxValueIndex);
        }

    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }

    //返回一个数组arr,arr长度[0,maxlen-1] arr中的每个值[0,maxValue - 1]
    public static int[] lenRandomValueRandom(int maxLen, int maxValue) {
        int len = (int) (Math.random() * maxLen);
        int[] ans = new int[len];
        for (int i = 0; i < len; i++) {
            ans[i] = (int) (Math.random() * maxValue);
        }
        return ans;
    }

}
