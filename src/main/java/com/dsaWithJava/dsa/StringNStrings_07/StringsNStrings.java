package com.dsaWithJava.dsa.StringNStrings_07;

public class StringsNStrings {

    // print alphabet
    public static void printAlphabet(){
        String str = "";
        for (int i = 97; i < 123; i++) {
            str = str + (char) i;
        }
        System.out.println(str);
    }
    /*
    is there any problem with above function ??
    yes, In Java, String is immutable.
        Every time you concatenate a character:
            1. A new String object is created.
            2. The previous string's content is copied.
            3. The new character is appended.
            4. The old String becomes eligible for garbage collection.
        This creates unnecessary objects.

      my question is since object is created is unreferenced right. so GC will delete that then what is problem here ?
        But the problem is not whether GC can delete them. The problem is the cost of creating and collecting those objects repeatedly.
     */


    public static void printAlphabetUsingStringBuffer(){
        StringBuffer str = new StringBuffer();
        for (int i = 97; i < 123; i++) {
            str.append((char) i);
        }
        System.out.println(str);
    }
    /*
    1. How does StringBuffer work?
        - StringBuffer is mutable.
        - It maintains an internal character array (buffer).
        - append() modifies the existing buffer.
        - When capacity is insufficient, it creates a larger buffer and copies the existing content.
     */


    public static void printAlphabetUsingStringBuilder(){
        StringBuilder str = new StringBuilder();
        for (int i = 97; i < 123; i++) {
            str.append((char) i);
        }
        System.out.println(str);
    }
    /*
    Why StringBuilder?
        - Mutable: modifies the existing object.
        - Efficient for repeated concatenation.
        - Avoids creating a new String object on every iteration.

         Approach	                Time Complexity     	Space Complexity
        String concatenation	        O(n²)	                O(n²) total allocation
        StringBuilder	                O(n) amortized	        O(n)
     */



    /* Very Important  ==>> String vs StringBuilder vs StringBuffer

        Feature	                      String	             StringBuilder	        StringBuffer
     Mutable	                        No	                    Yes	                        Yes
     Thread-safe	                    Yes (immutable)	        No	                        Yes
     Synchronized methods	            No	                    No	                        Yes
    Performance for repeated append	    Lower	                Generally fastest	        Slightly slower
     Introduced	                       Java 1.0	                Java 5	                    Java 1.0


    Why do we have StringBuilder and StringBuffer?
    The main difference is synchronization.

    StringBuilder:
        - Not synchronized.
        - Suitable for single-threaded operations or when the object is not shared between threads.
        - Generally faster.

    StringBuffer:
        - Synchronized methods.
        - Suitable when multiple threads share and modify the same buffer.
        - Generally slower due to synchronization overhead.


     */



}
