import java.util.HashMap;

public class Task4_GetOrDefault {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);

        int score = map.getOrDefault("Mira", -1);

        if (score == -1)
            System.out.println("Not found");
        else
            System.out.println(score);
    }
}
