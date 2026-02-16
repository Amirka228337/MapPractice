import java.util.HashMap;
import java.util.Map;

public class Task6_Iteration {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);

        for (String key : map.keySet())
            System.out.println("Key: " + key);

        for (Integer val : map.values())
            System.out.println("Value: " + val);

        for (Map.Entry<String, Integer> e : map.entrySet())
            System.out.println(e.getKey() + "=" + e.getValue());
    }
}
