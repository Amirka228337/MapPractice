import java.util.HashMap;

public class Task15_EqualsMaps {
    public static void main(String[] args) {
        HashMap<String,Integer> m1 = new HashMap<>();
        HashMap<String,Integer> m2 = new HashMap<>();

        m1.put("Aida",85);
        m1.put("Azat",92);

        m2.put("Azat",92);
        m2.put("Aida",85);

        System.out.println(m1.equals(m2));
        System.out.println(m1.hashCode());
        System.out.println(m2.hashCode());
    }
}
