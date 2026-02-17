
import java.util.*;

public class HashMapPracticeAll {
    public static void main(String[] args) {

        // 1-5. Basics: Create, Put, Get, Remove
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Azat", 92);
        scores.put("Dana", 77);

        // containsKey is used to check existence before performing operations
        if (scores.containsKey("Aida")) {
            System.out.println("2. Aida's score: " + scores.get("Aida"));
        }

        // put returns the previous value associated with the key, or null if none
        Integer oldDanaScore = scores.put("Dana", 80);
        scores.remove("Azat");

        // 6-8. Utility Methods
        // getOrDefault avoids null checks by providing a fallback value
        int miraScore = scores.getOrDefault("Mira", 0);

        // putIfAbsent ensures we don't overwrite an existing entry
        scores.putIfAbsent("Mira", 88);

        // replace with 3 args updates ONLY if the current value matches the expected one (atomic-like)
        scores.replace("Aida", 85, 86);

        // 9-11. Iteration & Aggregation
        int maxScore = -1;
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (entry.getValue() > maxScore) maxScore = entry.getValue();
        }

        //  12. Word Frequency Counter
        String input12 = "Java is fun and Java is powerful and fun";
        String[] words12 = input12.toLowerCase().split(" ");
        Map<String, Integer> wordCounts = new HashMap<>();
        for (String word : words12) {
            // Standard idiom for counting occurrences
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }

        //  13. Character Frequency
        String input13 = "Mississippi";
        Map<Character, Integer> charCounts = new HashMap<>();
        for (char c : input13.toCharArray()) {
            charCounts.put(c, charCounts.getOrDefault(c, 0) + 1);
        }

        // 14. Group Words by Length
        String[] words14 = {"hi", "book", "java", "sun", "loop", "map"};
        Map<Integer, ArrayList<String>> grouped = new HashMap<>();
        for (String w : words14) {
            // computeIfAbsent initializes the list only when the length (key) is first seen
            grouped.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        }

        // 15. First Non-Repeating Character
        String input15 = "swiss";
        // LinkedHashMap is used to maintain the insertion order of characters
        Map<Character, Integer> freq15 = new LinkedHashMap<>();
        for (char c : input15.toCharArray()) freq15.put(c, freq15.getOrDefault(c, 0) + 1);

        Character firstUnique = null;
        for (var entry : freq15.entrySet()) {
            if (entry.getValue() == 1) {
                firstUnique = entry.getKey();
                break;
            }
        }

        // 16. Two-Sum (Index Map)
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            // Check if the required number to reach target was already seen
            if (indexMap.containsKey(complement)) {
                System.out.println("16. Indices: " + indexMap.get(complement) + ", " + i);
                break;
            }
            indexMap.put(nums[i], i);
        }

        // 17. Detect Duplicates
        String[] items17 = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        Map<String, Integer> counts17 = new HashMap<>();
        for (String s : items17) counts17.put(s, counts17.getOrDefault(s, 0) + 1);

        // 18. Equals & Order-Insensitivity
        Map<String, Integer> m1 = new HashMap<>(Map.of("A", 1, "B", 2));
        Map<String, Integer> m2 = new HashMap<>(Map.of("B", 2, "A", 1));
        // HashMap equals() checks content, ignoring the internal order of entries
        boolean areEqual = m1.equals(m2);

        // 19. Remove Entries Conditionally
        Map<String, Integer> students = new HashMap<>();
        students.put("Aida", 40); students.put("Azat", 80);
        // Using an explicit Iterator is mandatory to avoid ConcurrentModificationException during removal
        Iterator<Map.Entry<String, Integer>> it = students.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < 60) it.remove();
        }

        // 20. Merge Scores
        Map<String, Integer> s1 = new HashMap<>(Map.of("Aida", 40, "Azat", 35));
        Map<String, Integer> s2 = Map.of("Azat", 10, "Mira", 45);
        // merge() applies the sum function only if the key exists in both maps
        s2.forEach((name, val) -> s1.merge(name, val, Integer::sum));

        // 21. Invert a Map (Handling Collisions)
        Map<String, Integer> studentScores = Map.of("Aida", 80, "Azat", 90, "Dana", 80);
        Map<Integer, List<String>> inverted = new HashMap<>();
        // Maps the score back to a list of students who achieved it
        studentScores.forEach((name, score) ->
                inverted.computeIfAbsent(score, k -> new ArrayList<>()).add(name));

        System.out.println("21. Inverted Result: " + inverted);
        // 22. Top-K Frequent Words
        List<Map.Entry<String, Integer>> list = new ArrayList<>(wordCounts.entrySet());

        list.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        int k = 2;
        for (int i = 0; i < Math.min(k, list.size()); i++) {
            System.out.println(list.get(i).getKey() + ": " + list.get(i).getValue());
        }

    }
}
