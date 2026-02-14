import java.util.*;

public class HighLowFrequency {
    public static void main(String[] args) {
        String s = "banana";
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        char highestChar = 0;
        char lowestChar = 0;
        int highestFreq = Integer.MIN_VALUE;
        int lowestFreq = Integer.MAX_VALUE;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            char ch = entry.getKey();
            int freq = entry.getValue();
            if (freq > highestFreq) {
                highestFreq = freq;
                highestChar = ch;
            }
            if (freq < lowestFreq) {
                lowestFreq = freq;
                lowestChar = ch;
            }
        }
        System.out.println("Highest frequency char: " + highestChar + " -> " + highestFreq);
        System.out.println("Lowest frequency char: " + lowestChar + " -> " + lowestFreq);
    }
}
