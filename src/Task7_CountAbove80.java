import java.util.HashMap;

public class Task7_CountAbove80 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Dana", 70);
        map.put("Azat", 92);

        int count = 0;

        for (int score : map.values())
            if (score >= 80)
                count++;

        System.out.println("Count >= 80: " + count);
    }
}
