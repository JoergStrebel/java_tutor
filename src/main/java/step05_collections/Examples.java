package step05_collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Step 5 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step05_collections/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) {

        // --- List: an array that can grow ---------------------------------------------

        // The <String> is a type parameter: this is a List OF Strings, and the compiler
        // will refuse anything else. The empty <> on the right is the "diamond" -- the
        // compiler infers the same type, so you do not write it twice.
        List<String> names = new ArrayList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("Alan");

        System.out.println("names          = " + names);   // Lists print nicely, unlike arrays
        System.out.println("size()         = " + names.size());
        System.out.println("get(0)         = " + names.get(0));
        System.out.println("contains(Ada)  = " + names.contains("Ada"));
        System.out.println("indexOf(Alan)  = " + names.indexOf("Alan"));
        System.out.println();

        names.remove("Grace");
        System.out.println("after remove   = " + names);
        names.add(0, "Barbara");
        System.out.println("after insert   = " + names);
        System.out.println();

        // --- List.of is IMMUTABLE -------------------------------------------------------

        List<String> fixed = List.of("a", "b", "c");
        System.out.println("List.of(...)   = " + fixed);
        try {
            fixed.add("d");
        } catch (UnsupportedOperationException e) {
            System.out.println("fixed.add(\"d\") -> UnsupportedOperationException");
            System.out.println("  List.of gives an IMMUTABLE list. To modify, copy it first:");
        }
        List<String> mutable = new ArrayList<>(fixed);
        mutable.add("d");
        System.out.println("  new ArrayList<>(fixed) then add -> " + mutable);
        System.out.println();

        // --- The autoboxing trap on List<Integer> ----------------------------------------

        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
        System.out.println("numbers            = " + numbers);
        numbers.remove(1);                       // int -> remove BY INDEX
        System.out.println("remove(1)          = " + numbers + "   <- removed index 1!");
        numbers.remove(Integer.valueOf(30));     // Integer -> remove BY VALUE
        System.out.println("remove(valueOf(30))= " + numbers + "      <- removed the value 30");
        System.out.println();

        // --- Set: no duplicates -----------------------------------------------------------

        Set<String> tags = new HashSet<>(List.of("java", "jvm", "java"));
        System.out.println("HashSet        = " + tags + "   <- no duplicates, order not kept");

        Set<String> ordered = new LinkedHashSet<>(List.of("zebra", "apple", "zebra"));
        System.out.println("LinkedHashSet  = " + ordered + "  <- insertion order kept");

        // add() returns false when the element was already present -- a handy "was this new?"
        Set<String> seen = new HashSet<>();
        System.out.println("first add(\"x\") = " + seen.add("x"));
        System.out.println("second add(\"x\")= " + seen.add("x"));
        System.out.println();

        // --- Map: keys to values ------------------------------------------------------------

        Map<String, Integer> ages = new HashMap<>();
        ages.put("Ada", 36);
        ages.put("Grace", 45);

        System.out.println("ages               = " + ages);
        System.out.println("get(\"Ada\")         = " + ages.get("Ada"));
        System.out.println("get(\"Nobody\")      = " + ages.get("Nobody") + "   <- null, not an error");
        System.out.println("getOrDefault       = " + ages.getOrDefault("Nobody", 0));
        System.out.println("containsKey(\"Ada\") = " + ages.containsKey("Ada"));
        System.out.println();

        // The three counting idioms, all equivalent:
        List<String> words = List.of("a", "b", "a", "c", "a");

        Map<String, Integer> byGetOrDefault = new LinkedHashMap<>();
        for (String w : words) {
            byGetOrDefault.put(w, byGetOrDefault.getOrDefault(w, 0) + 1);
        }
        System.out.println("getOrDefault : " + byGetOrDefault);

        Map<String, Integer> byMerge = new LinkedHashMap<>();
        for (String w : words) {
            byMerge.merge(w, 1, Integer::sum);
        }
        System.out.println("merge        : " + byMerge);
        System.out.println();

        // Values that are themselves collections -- computeIfAbsent is the key idiom.
        Map<Integer, List<String>> byLength = new LinkedHashMap<>();
        for (String w : List.of("ab", "c", "de", "f")) {
            byLength.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        }
        System.out.println("grouped by length: " + byLength);
        System.out.println();

        // --- Iterating a Map ----------------------------------------------------------------

        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println("  " + entry.getKey() + " is " + entry.getValue());
        }
        System.out.println("  keySet() = " + ages.keySet());
        System.out.println("  values() = " + ages.values());
        System.out.println();

        // --- Which Map should I use? ----------------------------------------------------------

        Map<String, Integer> hash = new HashMap<>();
        Map<String, Integer> linked = new LinkedHashMap<>();
        Map<String, Integer> tree = new TreeMap<>();
        for (String k : List.of("pear", "apple", "fig")) {
            hash.put(k, k.length());
            linked.put(k, k.length());
            tree.put(k, k.length());
        }
        System.out.println("HashMap       (no order promised) : " + hash);
        System.out.println("LinkedHashMap (insertion order)   : " + linked);
        System.out.println("TreeMap       (sorted by key)     : " + tree);
        System.out.println();
        System.out.println("Default to HashMap. Reach for LinkedHashMap when you want output");
        System.out.println("you can predict, and TreeMap when you want it sorted by key.");
        System.out.println();

        // --- Sorting a List --------------------------------------------------------------------

        List<String> fruit = new ArrayList<>(List.of("banana", "fig", "apple", "kiwi"));

        fruit.sort(Comparator.naturalOrder());
        System.out.println("alphabetical      : " + fruit);

        fruit.sort(Comparator.comparingInt(String::length));
        System.out.println("by length         : " + fruit);

        fruit.sort(Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder()));
        System.out.println("length, then a-z  : " + fruit);

        fruit.sort(Comparator.<String>naturalOrder().reversed());
        System.out.println("reverse alphabetical: " + fruit);
        System.out.println();
        System.out.println("sort() rearranges the list IN PLACE and returns nothing.");
    }
}
