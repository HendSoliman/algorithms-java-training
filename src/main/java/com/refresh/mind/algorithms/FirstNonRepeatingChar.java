package com.refresh.mind.algorithms;

public class FirstNonRepeatingChar {
    
    
    static char findFirstNonRepeatingChar(String str) {

//        // loop via char and save occurrence in map
//        HashMap<Character, Integer> counts = new HashMap<>();
//
//        str.chars().mapToObj(c -> (char) c).forEach(c -> {
//            counts.put(c, counts.getOrDefault(c, 0) + 1);
//        });
//        // Step 2: Find the first char with count 1
//        for (char c : str.toCharArray()) {
//            if (counts.get(c) == 1) {
//                return c;
//            }
//        }
//        return '\0'; // Return null char if none found
//    }


//        -------Using Array of Int ----
//        int[] charCounts = new int[256]; // For ASCII
        
        if (str.isEmpty()) return '_';
        int[] charCounts = new int[256];
        // fill teh array
        for (int i = 0; i < str.length(); i++) {
            charCounts[str.charAt(i)]++;
        }
        
        // find the unique
        for (int i = 0; i < str.length(); i++) {
            if (charCounts[str.charAt(i)] == 1) {
                return str.charAt(i);
            }
        }
        return '_';
        
    }
}

//        -------Using  stream .  declarative----
//        return str.chars() // IntStream of character codes
//                  .mapToObj(c -> (char) c) // Convert to Stream<Character>
//                  .collect(Collectors.groupingBy(
//                          Function.identity(),
//                          LinkedHashMap::new, // Maintains insertion order
//                          Collectors.counting()
//                  ))
//                  .entrySet()
//                  .stream()
//                  .filter(entry -> entry.getValue() == 1)
//                  .map(Map.Entry::getKey)
//                  .findFirst()
//                  .orElse('\0');

