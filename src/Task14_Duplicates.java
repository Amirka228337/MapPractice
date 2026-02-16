import java.util.HashMap;

public class Task14_Duplicates {
    public static void main(String[] args) {
        String[] arr = {"apple","banana","apple","orange","banana","kiwi"};
        HashMap<String,Integer> map = new HashMap<>();

        for (String s : arr)
            map.put(s, map.getOrDefault(s,0)+1);

        for (String key : map.keySet()) {
            if (map.get(key) == 1)
                System.out.println("Unique: " + key);
            else
                System.out.println("Duplicate: " + key + " -> " + map.get(key));
        }
    }
}
