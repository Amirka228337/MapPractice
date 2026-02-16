import java.util.HashMap;

public class Task2_GetContains {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);

        if (map.containsKey("Aida")) {
            System.out.println("Aida score: " + map.get("Aida"));
        }

        if (map.containsKey("Mira")) {
            System.out.println(map.get("Mira"));
        } else {
            System.out.println("Mira not found");
        }
    }
}
