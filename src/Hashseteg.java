/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pragyadhital
 */
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import java.util.Iterator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class Hashseteg 
{
    public static void main(String[] args)
    {
        HashSet<String> hs = new HashSet<>();
        // Add function
        hs.add("Apple");
        hs.add("Kiwi");
        hs.add("Orange");
        hs.add("Mango");
        hs.add("Banana");
        
        System.out.println("HashSet: " + hs);
        
        // Contains function
        System.out.println("Contains Mango? " + hs.contains("Mango"));
        
        //Remove function
        hs.remove("Banana");
        System.out.println("Banana removed from HashSet: " + hs);
        //Size function
        hs.size();
        System.out.println("Size of HashSet is: " + hs.size());
        
        hs.clear();
        System.out.println("HashSet is cleared : " + hs);
        
        System.out.println("HashSet is Empty? : " + hs.isEmpty());
        
        
        LinkedHashSet<String> ls = new LinkedHashSet<>();
        
        // Add function
        ls.add("Apple");
        ls.add("Kiwi");
        ls.add("Orange");
        ls.add("Mango");
        ls.add("Banana");
        
        System.out.println("LinkedHashSet: " + ls);
        
        // Contains function
        System.out.println("Contains Mango? " + ls.contains("Mango"));
        
        //Remove function
        ls.remove("Banana");
        System.out.println("Banana removed from HashSet: " + ls);
        //Size function
        ls.size();
        System.out.println("Size of LinkedHashSet is: " + ls.size());
        
        ls.clear();
        System.out.println("LinkedHashSet is cleared : " + ls);
        
        System.out.println("LinkedHashSet is Empty? : " + ls.isEmpty());
        
        TreeSet<String> ts = new TreeSet<>();
        
        // Add function
        ts.add("10");
        ts.add("15");
        ts.add("20");
        ts.add("25");
        ts.add("60");
        
        System.out.println("TreeSet: " + ts);
        System.out.println("First number in TreeSet: " + ts.first());
        System.out.println("Last number in TreeSet: " + ts.last());
        System.out.println("Highest number in TreeSet: " + ts.higher("40"));
        System.out.println("pollFirst: " + ts.pollFirst());
        System.out.println("pollLast: " + ts.pollLast());
        System.out.println("clone: " + ts.clone());
        
        HashMap<String , String> hm = new HashMap<>();
        
        // Add function
        hm.put("ap" , "Apple");
        hm.put("ki" , "Kiwi");
        hm.put("or" , "Orange");
        hm.put("ma" , "Mango");
        hm.put("ba" , "Banana");
        
        
        System.out.println("HashMap: " + hm);
        System.out.println("Apple: " + hm.get("Apple"));
        System.out.println("has in: " + hm.containsKey("or"));
        System.out.println("removed: " + hm.remove("Apple"));
        System.out.println("Contains kiwi?: " + hm.containsValue("Kiwi"));
        System.out.println("removed: " + hm.remove("Apple"));
        System.out.println("Size of LinkedHashMap is: " + hm.size());
        
        LinkedHashMap<String , Integer> lhm = new LinkedHashMap<>();
        
        // Add function
        lhm.put("Apple", 20);
        lhm.put( "Kiwi", 50);
        lhm.put( "Mango", 40);
        lhm.put( "Banana", 100);
        
        
        System.out.println("LinkedHashMap: " + lhm);
        System.out.println("Apple: " + lhm.get("Apple"));
        System.out.println("has in: " + hm.containsKey("or"));
        System.out.println("removed: " + lhm.remove("Apple"));
        System.out.println("Contains kiwi?: " + hm.containsValue("Kiwi"));
        System.out.println("removed: " + hm.remove("Apple"));
        System.out.println("Size of HashMap is: " + hm.size());
        
        TreeMap<Integer, String> tm = new TreeMap<>();
            tm.put(3, "Apple");
            tm.put(1, "Mango");
            tm.put(2, "Banana");
            tm.put(5, "Grapes");
            tm.put(4, "Orange");

            System.out.println("TreeMap: " + tm);

            System.out.println("First Key: " + tm.firstKey());
            System.out.println("Last Key: " + tm.lastKey());

            System.out.println("Higher Key than 3: " + tm.higherKey(3));
            System.out.println("Lower Key than 3: " + tm.lowerKey(3));

            System.out.println("Ceiling Key 3: " + tm.ceilingKey(3));
            System.out.println("Floor Key 3: " + tm.floorKey(3));

            System.out.println("Key Set: " + tm.keySet());
            System.out.println("Values: " + tm.values());
            System.out.println("Entry Set: " + tm.entrySet());

    


    }
}
