package class01;

/**
 * Description:学习
 *
 * @author 敲代码
 * @Create 2025/8/1 16:05
 * @Version 1.0
 * 位运算
 */
public class Code06_printB {

    //打印这个数的32位的数是什么？
    public static void print(int num) {
        for (int i = 31; i >= 0; i--) {
            //   &运算：1和0是0，1和1是1，0和1是0，0和0是0 有且的意思
            //  1 << i：   <<:向左移动31位 左移其实是乘以2 1向左移动i位
            System.out.print((num & (1 << i)) == 0 ? "0" : "1");

        }
        System.out.println();// 最后打印的是32位数
    }

    public static void main(String[] args) {
        //int底层是32位  long 64位
        //int num = 4;
        //print(num);
        //
        //int test = 1123123;
        //print(test);
        //print(test<<1); //test*(2^1)
        //print(test<<2);
        //print(test<<3);

        //int b = 123823138;
        //int c = -b;
        //print(b);
        //print(c);

        //int a = 12319283;
        //int b = 3819283;
        //print(a);
        //print(b);
        //print(a ^ b);
        //System.out.println("=======");
        //print(a | b);//只要有1都为1
        //print(a & b);
        //print(a ^ b);//都是1为0，都是0为0,其中有个为1则为1，相同为0，不同为1


        //int a = Integer.MIN_VALUE;
        //print(a);
        //print(a >> 1); // 带符号右移 符号位为1，不够的数补1去填补空位
        //print(a >>> 1); // 不带符号右移  不够的数补0去填补空位


        //int c = 5;
        //int d = -c;
        //d = (~c+1);  //取反的写法 取反+1
        //System.out.println(c);
        //System.out.println(d);

        int c = Integer.MIN_VALUE;
        int d = ~c+1;
        System.out.println(c);
        System.out.println(d);
    }
}
