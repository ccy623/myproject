package class01;

/**
 * Description:学习
 *
 * @author 敲代码
 * @Create 2025/8/4 15:18
 * @Version 1.0
 * 求阶乘的和
 *
 * 这段代码的功能是：
 * 调用f1函数计算参数4的阶乘和
 * f1函数内部计算1!+2!+3!+4!=1+2+6+24=33
 * 将计算结果33赋值给sum变量
 * 最后输出打印sum的值33
 * 简单来说，就是计算并输出前4个正整数的阶乘之和。
 *
 *  题目: 给定一个参数N ，
 *  返回：1！+2！+3！+4！。。。+N！的结果
 */
public class Code01_SumOfFactorial{

    public static void main(String[] args) {
        long sum = f1(10);
        System.out.println(sum);
    }

    public  static long  f1(int n) {
        long ans = 0;
        long cur = 1;
        for (int i = 1; i <=n ; i++) {
            cur *= i;
            ans += cur;

        }
        return ans;
    }



}
