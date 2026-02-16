import java.util.HashMap;

public class Task3_UpdateRemove {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Dana", 77);
        map.put("Azat", 92);

        // update
        Integer oldValue = map.put("Dana", 80);
        System.out.println("Old value: " + oldValue);
        System.out.println(map);

        // remove
        System.out.println("Removed Azat: " + map.remove("Azat"));
        System.out.println("Removed NonExisting: " + map.remove("NonExisting"));
    }
}
