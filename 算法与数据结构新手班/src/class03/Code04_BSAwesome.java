package class03;

/**
 * @author ccy
 * @version 1.0
 * @date 2025/8/20 18:09
 * @description: TODO
 * 找局部最小的值
 */
public class Code04_BSAwesome {
    //arr整体无无序
    //arr相邻的数不相等
    public static int oneMinIndex(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int N = arr.length;
        if (N == 1) {
            return 0; //0位置局部最小
        }

        if (arr[0] < arr[1]) {
            return 0;//左边和右边比较
        }
        if (arr[N - 1] < arr[N - 2]) {
            return N - 1; //最右边和左边比较
        }
        int L = 0;
        int R = N-1;
        int ans = -1;
        while(L <= R){
            int mid = (L+R) / 2;
            if(arr[mid] < arr[mid -1] && arr[mid] < arr[mid + 1]){
                ans = mid;
                break;
            }else{
                // 1 左>  我  我 > 右
                // 2 左 < 我  我 < 右
                // 3 左 < 我  我 > 右

                if(arr[mid] > arr[mid -1 ]){
                    R = mid -1; //往左边找

                }else{ //arr[mid] > arr[mid+1]
                    L = mid + 1;//往右边找
                }
            }

        }
        return ans;

    }
    //生成随机数组 且相邻数不相等

    public static int[]  randomArray(int maxLen,int maxValue){
        int len =(int) (Math.random() * maxLen);
        int[] arr = new int[len];
        if(len > 0){
            arr[0] = (int)(Math.random() * maxValue);
            for (int i = 1; i < len; i++) {
                do{
                   arr[i] = (int) (Math.random() * maxValue);
                }while (arr[i] == arr[i-1]);
            }
        }
        return arr;
    }

    public static boolean check(int[]arr ,int minIndex){
        if(arr.length == 0){
            return minIndex == -1;
        }
        return true;
    }

    public static void main(String[] args){

    }

}
