import java.util.HashMap;

public class Task5_Replace {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);

        map.replace("Aida", 85, 86);
        map.replace("Aida", 90);

        System.out.println(map);
    }
}
