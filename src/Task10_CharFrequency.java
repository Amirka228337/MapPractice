import java.util.HashMap;

public class Task10_CharFrequency {
    public static void main(String[] args) {
        String s = "Mississippi";
        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        System.out.println(map);
    }
}
