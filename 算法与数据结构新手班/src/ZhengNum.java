import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * @author ccy
 * @version 1.0
 * @date 2025/8/14 14:15
 * @description: TODO
 */
public class ZhengNum {

    public static int[] generateNumber(int count, int min, int max) {
        int[] number = new int[count];
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            number[i] = random.nextInt(max - min + 1) + min;

        }
        return number;
    }

    public static Map<Integer, Integer> numberOccurence(int[] numbers) {
        HashMap<Integer, Integer> countHashMap = new HashMap();
        for (int number : numbers) {
            countHashMap.put(number, countHashMap.getOrDefault(number, 0) + 1);
        }
        return countHashMap;

    }

    public static int findMostNum(Map<Integer, Integer> countHashMap) {
        int mostFequent = -1;
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> entry : countHashMap.entrySet()) {
            if (entry.getValue() > maxCount){
                maxCount = entry.getValue();
                mostFequent = entry.getKey();
            }
        }
      return mostFequent;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();


    }
}
