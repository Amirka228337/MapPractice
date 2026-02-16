import java.util.*;

public class Task19_TopKFrequent {
    public static void main(String[] args) {

        String text = "java is fun and java is powerful and fun java";
        String[] words = text.toLowerCase().split(" ");

        HashMap<String,Integer> map = new HashMap<>();

        for (String w : words)
            map.put(w, map.getOrDefault(w,0)+1);

        List<Map.Entry<String,Integer>> list =
                new ArrayList<>(map.entrySet());

        list.sort((a,b) -> b.getValue() - a.getValue());

        for (int i = 0; i < 2 && i < list.size(); i++)
            System.out.println(list.get(i));
    }
}
