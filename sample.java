import java.util.HashMap;
import java.util.Map;

public class sample {
    public static void main(String[] args) {
        
        int[] arr = {1, 3, 2, 3, 4, 1, 3, 2, 1, 1};
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

       
        int maxFreq = 0;
        int element = -1;
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                element = entry.getKey();
            }
        }

        System.out.println("Element with max frequency: " + element);
        System.out.println("Frequency: " + maxFreq);
    }
}
