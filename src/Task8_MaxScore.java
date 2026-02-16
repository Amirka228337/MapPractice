import java.util.HashMap;
import java.util.Map;

public class Task8_MaxScore {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);
        map.put("Dana", 70);

        int max = 0;
        String name = "";

        for (Map.Entry<String, Integer> e : map.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                name = e.getKey();
            }
        }

        System.out.println("Top student: " + name + " -> " + max);
    }
}
