import java.util.*;

public class Task18_InvertMap {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",85);
        map.put("Dana",90);

        HashMap<Integer, ArrayList<String>> inverted = new HashMap<>();

        for (Map.Entry<String,Integer> e : map.entrySet()) {
            inverted
                    .computeIfAbsent(e.getValue(), k -> new ArrayList<>())
                    .add(e.getKey());
        }

        System.out.println(inverted);
    }
}
