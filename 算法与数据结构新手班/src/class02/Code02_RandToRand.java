package class02;

/**
 * Description:随机值概率
 *
 * @author 敲代码
 * @Create 2025/8/5 15:23
 * @Version 1.0
 * 随机值概率
 */
public class Code02_RandToRand {
    public static void main(String[] args) {
        System.out.println("测试开始");
        // Math.random() ->double ->[0,1)

        //测试Math.random() 等概率
        int testTime = 10000000;
        int count = 0;
        for (int i = 0; i < testTime; i++) {
            if (Math.random() < 0.75) {
                count++;
            }
        }
        System.out.println((double) count / (double) testTime);


        System.out.println("========================");

        // [0,1) -> [0,8)
        //double ans =   Math.random() * 8;
        count = 0;
        for (int i = 0; i < testTime; i++) {
            if (Math.random() * 8 < 5) {  //8分之5
                count++;
            }

        }
        System.out.println((double) count / (double) testTime);
        System.out.println((double) 5 / (double) 8);

        int k = 9;
        //[0,9) -> [0,8]

        int[] counts = new int[9];
        for (int i = 0; i < testTime; i++) {
            int ans = (int) (Math.random() * k);
            counts[ans]++;
        }
        for (int i = 0; i < k; i++) {
            System.out.println(i + "这个数，出现了" + counts[i] + "次");
        }

        System.out.println("-----------------------");

        count = 0;
        double x = 0.7;// 0.7的平方是0.49
        for (int i = 0; i < testTime; i++) {
            if (xToPow3() < x) {
                count++;
            }
        }
        System.out.println((double) count / (double) testTime); //0.49
        System.out.println(Math.pow(x, 3));//0.49

        System.out.println("=====================");
        System.out.println("测试等概率返回");
        count = 0;
        for (int i = 0; i < testTime; i++) {
            if (f2() == 0) {
                count++;
            }

        }
        System.out.println((double) count / (double) testTime);


        System.out.println("测试0-7等概率返回============");
        //测试0-7等概率返回
        counts = new int[8];
        for (int i = 0; i < testTime; i++) {
            int num = g();
            counts[num]++;

        }
        for (int i = 0; i < 8; i++) {
            System.out.println(i+"这个数，出现了"+counts[i] + "次");
        }


    }

    //返回[0,1)的一个小数
    //任意的x,x属于[0,1)范围上的数出现概率由原来的x调整为x平方
    public static double xToPow2() {
        return Math.max(Math.random(), Math.random());
    }

    public static double xToPow3() {
        return Math.max(Math.random(), Math.max(Math.random(), Math.random()));
    }


    //lib里的不能改
    public static int f1() {
        return (int) (Math.random() * 5) + 1;
    }

    // 随机机制 只能用f1
    //等概率返回0和1
    // 0和1 等概率返回方法
    public static int f2() {
        int ans = 0;
        do {
            ans = f1();
        } while (ans == 3);
        // 1 2 返回0  4 5 返回1
        return ans < 3 ? 0 : 1;
    }

    //等到000~111 做到等概率  0-7等概率返回一个
    public static int f3() {
        return (f2() << 2) + (f2() << 1) + (f2() << 0);
    }

    // 0~6等概率返回
    public static int f4() {
        int ans = 0;
        do{
          ans = f3();
        }while( ans == 7);
        return ans;
    }

    public static int g(){
        return f4() +1;
    }

    //你只能知道，x会以固定概率返回0和1，但是x的内容，你看不到

    public static int x(){
       return Math.random() < 0.84 ? 0 : 1;
    }

    //等概率返回0和1
    public  static int y(){
        int ans = 0;
        do{
            ans = x();
        }while(ans == x());
        //ans = 0 1
        // ans = 1 0
        return ans;
    }
}


