import java.util.*;

public class SparseArrays {
    public static List<Integer> matchingStrings(List<String> stringList, List<String> queries) {
        Map<String, Integer> freq = new HashMap<>();

        for (String s : stringList) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        List<Integer> res = new ArrayList<>();

        for (String q : queries) {
            res.add(freq.getOrDefault(q, 0));
        }
        
        return res;
    }
}
