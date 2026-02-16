import java.util.*;

public class Task16_RemoveConditionally {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",55);
        map.put("Dana",40);

        Iterator<Map.Entry<String,Integer>> it = map.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<String,Integer> e = it.next();
            if (e.getValue() < 60)
                it.remove();
        }

        System.out.println(map);
    }
}
