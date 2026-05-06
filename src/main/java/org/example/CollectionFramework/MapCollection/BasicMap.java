package org.example.CollectionFramework.MapCollection;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class BasicMap {
    /*
    Maps store data as key-value pairs where keys are unique. Different implementations provide hashing, ordering, reference-based and concurrent behaviors.

    Implements the Map interface. It stores elements in key-value pairs, where, Keys are unique. and Values can be duplicated.

    -Internally uses Hashing, hence allows efficient key-based retrieval, insertion, and removal with an average of O(1) time.
    -HashMap is not thread-safe, to make it synchronized, use Collections.synchronizedMap().
    -Insertion order is not preserved in HashMap. To preserve the insertion order, LinkedHashMap is used and to maintain sorted order, TreeMap is used.
    -HashMap allows one null key and multiple null values. If a null key is added multiple times, it overwrites the previous value.
     */
    public void learnMap() {
        HashMap<String, Integer> hashMapEntry = new HashMap<>();
        hashMapEntry.put("name", 29);
        hashMapEntry.put("Age", 40);
        hashMapEntry.put("John", 25);
        hashMapEntry.put("Jane", 30);
        hashMapEntry.put("Jim", 35);
        System.out.println("hashMapEntry" + Arrays.asList(hashMapEntry));

        for(Map.Entry<String, Integer> entry : hashMapEntry.entrySet()){
            System.out.println("Key is " + entry.getKey() + " Value is " + entry.getValue());

        }
    }
}

