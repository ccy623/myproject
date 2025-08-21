package class02;

/**
 * Description:前缀和
 *
 * @author 敲代码
 * @Create 2025/8/5 15:07
 * @Version 1.0
 * 前缀和
 */
public class Code01_PreSum {


    public static class RangeSum2 {
        private int[] preSum;

        public RangeSum2(int[] array) {
            int N = array.length;
            preSum = new int[N];
            preSum[0] = array[0];
            for (int i = 1; i < N; i++) {
                preSum[i] = preSum[i - 1] + array[i];
            }
        }

        public int rangeSum(int L, int R) {
            return L == 0 ? preSum[R] : preSum[R] - preSum[L - 1];

        }
    }
}
