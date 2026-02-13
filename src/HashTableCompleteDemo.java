import java.util.*;

public class HashTableCompleteDemo {

    /* =========================================================
       1️⃣ HASH TABLE BASICS – Library Management System
    ========================================================= */
    public static void librarySystemDemo() {
        System.out.println("===== Library System (HashMap Basics) =====");

        // Initial capacity 16, Load factor 0.75
        HashMap<String, String> library = new HashMap<>(16, 0.75f);

        // Key-Value Mapping (ISBN -> Book Title)
        library.put("978-0134685991", "Effective Java");
        library.put("978-0596009205", "Head First Java");
        library.put("978-0132350884", "Clean Code");

        // O(1) Lookup
        System.out.println("Lookup ISBN 978-0134685991: "
                + library.get("978-0134685991"));

        System.out.println("Current Size: " + library.size());

        int capacity = 16;
        float loadFactor = 0.75f;
        int threshold = (int)(capacity * loadFactor);

        System.out.println("Resize Threshold: " + threshold);
        System.out.println();
    }

    /* =========================================================
       2️⃣ COLLISION EXAMPLE
    ========================================================= */
    public static void collisionDemo() {
        System.out.println("===== Collision Example =====");

        String s1 = "Aa";
        String s2 = "BB";

        System.out.println("HashCode of 'Aa': " + s1.hashCode());
        System.out.println("HashCode of 'BB': " + s2.hashCode());

        if (s1.hashCode() == s2.hashCode()) {
            System.out.println("Collision Occurred! Same bucket index.");
        }
        System.out.println();
    }

    /* =========================================================
       3️⃣ ARRAY vs HASH TABLE SEARCH
    ========================================================= */
    static class Employee {
        int id;
        String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    public static void arrayVsHashDemo() {
        System.out.println("===== Array vs Hash Table =====");

        // Array Approach (O(n))
        Employee[] employees = {
                new Employee(1001, "Alice"),
                new Employee(1002, "Bob"),
                new Employee(1003, "Charlie")
        };

        long start = System.nanoTime();
        for (Employee emp : employees) {
            if (emp.id == 1003) {
                System.out.println("Array Found: " + emp.name);
                break;
            }
        }
        long end = System.nanoTime();
        System.out.println("Array Search Time: " + (end - start) + " ns");

        // HashMap Approach (O(1))
        HashMap<Integer, String> empMap = new HashMap<>();
        empMap.put(1001, "Alice");
        empMap.put(1002, "Bob");
        empMap.put(1003, "Charlie");

        start = System.nanoTime();
        String name = empMap.get(1003);
        end = System.nanoTime();

        System.out.println("Hash Found: " + name);
        System.out.println("Hash Search Time: " + (end - start) + " ns");
        System.out.println();
    }

    /* =========================================================
       4️⃣ CUSTOM HASH TABLE (Modulo Hashing + Chaining)
    ========================================================= */
    static class SimpleHashTable {

        static class Entry {
            String key;
            String value;
            Entry next;

            Entry(String key, String value) {
                this.key = key;
                this.value = value;
            }
        }

        private Entry[] buckets;
        private int size = 10;

        public SimpleHashTable() {
            buckets = new Entry[size];
        }

        private int hash(String key) {
            return Math.abs(key.hashCode()) % size;
        }

        public void put(String key, String value) {
            int index = hash(key);
            Entry newEntry = new Entry(key, value);

            if (buckets[index] == null) {
                buckets[index] = newEntry;
            } else {
                // Chaining (insert at head)
                newEntry.next = buckets[index];
                buckets[index] = newEntry;
            }
        }

        public String get(String key) {
            int index = hash(key);
            Entry current = buckets[index];

            while (current != null) {
                if (current.key.equals(key)) {
                    return current.value;
                }
                current = current.next;
            }
            return null;
        }
    }

    public static void customHashTableDemo() {
        System.out.println("===== Custom Hash Table (Chaining) =====");

        SimpleHashTable phoneBook = new SimpleHashTable();
        phoneBook.put("Alice", "555-0101");
        phoneBook.put("Bob", "555-0102");
        phoneBook.put("Charlie", "555-0103");

        System.out.println("Alice: " + phoneBook.get("Alice"));
        System.out.println("Bob: " + phoneBook.get("Bob"));
        System.out.println();
    }

    /* =========================================================
       5️⃣ FREQUENCY COUNTING – Website Analytics
    ========================================================= */
    public static void webAnalyticsDemo() {
        System.out.println("===== Website Analytics =====");

        String[] logs = {
                "/home", "/products", "/home", "/about",
                "/products", "/home", "/contact", "/products", "/home"
        };

        HashMap<String, Integer> viewCounts = new HashMap<>();

        for (String page : logs) {
            viewCounts.put(page,
                    viewCounts.getOrDefault(page, 0) + 1);
        }

        String mostVisited = "";
        int maxViews = 0;

        for (Map.Entry<String, Integer> entry : viewCounts.entrySet()) {
            if (entry.getValue() > maxViews) {
                maxViews = entry.getValue();
                mostVisited = entry.getKey();
            }
        }

        viewCounts.forEach((page, count) ->
                System.out.println(page + ": " + count + " views"));

        System.out.println("Most Visited: " + mostVisited +
                " (" + maxViews + " views)");
        System.out.println();
    }

    /* =========================================================
       6️⃣ WORD FREQUENCY – Keyword Extraction
    ========================================================= */
    public static void keywordExtractorDemo() {
        System.out.println("===== Keyword Extraction =====");

        String article = "Java is a programming language. " +
                "Java is widely used for enterprise applications. " +
                "Programming in Java requires understanding of OOP.";

        HashMap<String, Integer> wordFreq = new HashMap<>();

        String[] words = article.toLowerCase().split("\\s+");

        for (String word : words) {
            word = word.replaceAll("[^a-z]", "");
            if (!word.isEmpty()) {
                wordFreq.put(word,
                        wordFreq.getOrDefault(word, 0) + 1);
            }
        }

        wordFreq.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>
                        comparingByValue().reversed())
                .limit(5)
                .forEach(e ->
                        System.out.println(e.getKey() +
                                ": " + e.getValue()));
    }

    /* =========================================================
       MAIN METHOD – RUN EVERYTHING
    ========================================================= */
    public static void main(String[] args) {

        librarySystemDemo();
        collisionDemo();
        arrayVsHashDemo();
        customHashTableDemo();
        webAnalyticsDemo();
        keywordExtractorDemo();
    }
}
