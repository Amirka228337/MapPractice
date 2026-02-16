import java.util.*;

public class Task11_GroupByLength {
    public static void main(String[] args) {
        String[] arr = {"hi","book","java","sun","loop","map"};

        HashMap<Integer, ArrayList<String>> map = new HashMap<>();

        for (String word : arr) {
            map.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        }

        System.out.println(map);
    }
}
