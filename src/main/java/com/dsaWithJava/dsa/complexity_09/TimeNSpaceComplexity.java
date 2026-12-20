package com.dsaWithJava.dsa.complexity_09;

public class TimeNSpaceComplexity {
    /*
    we have 2 system(old, new) and 1 million element in array. Algorithm, linear search for target that does not exist in array.
    let's say: old machine will Execution time 10 sec n new one take 2 sec.

    my question is which machine has better time complexity ?? ols one or new one?
    Both machines have the same time complexity: O(n).

    Why is time complexity the same?
    Time Complexity != Time Taken.
    Time complexity measures how the number of operations grows when input size increases, not how many seconds the program takes on a particular machine.

    For example:
        - Old machine: 1 million operations take 10 seconds.
        - New machine: 1 million operations take 2 seconds.
    The new machine executes operations faster, but the algorithm still needs to check every element.

    Concept	Meaning
        Time complexity	                        How execution work grows with input size
        Execution time	                        Actual time taken to execute
        Space complexity	                    How much additional memory an algorithm uses



    // What do we consider when thinking about complexity
        1.always look for worst case complexity
        2.always look at the complexity for large/infinite data
        3. even though value of actual time(execution time) is difference, but they all are growing linearly
           we don't care about actual time, but we just care about how input is increase time also increase
           q. do we really consider constant in time complexity ?
           We ignore constants because time complexity focuses on how an algorithm's execution time grows as input size increases, rather than its actual execution speed.
        4. your graph look like O(n^3 + longN)
           From point 2. let's say you n = 1000, now if you look at the
                                        O((1000)^3 + log1000)
                                        O((1000)^3 + 3)
           does this 3 sec compare to 1000^3 as any significant ?? no why is this very small. hence ignore it.
           so, Alwasy ignore less dominator term.


      TIME COMPLEXITY

       BIG O notation (Upper bound)
           Word Defination
           ex: O(N^3) which means that the complexity (grapgh, relationship) it can't exceed n^3.

           math defination
                limit       f(n) /g(n)    <  infinity
             n->infinity

       BIG Ω (omega) Lower Bound
           word defination
           ex: if your alo take O(N^3) complexity which means that the complexity (grapgh, relationship) at least it will take n^3. but it will never be less than n^3.

           math defination
                limit       f(n) /g(n)    >  0
             n->infinity



        Q. what is algorithm has lower and upper as n^2.  how do we represent this ?
            O(n^2) and O(N^2)

        people whoo are math it will say that this is very repitative so we can represent using the  Theta notation.

        Theta Notation:
        words
        ex: Θ(n^2) which menas both(upper and lower bound) is equal to n^2.

        math
          0  <     limit       f(n) /g(n)    < infinity
                n->infinity

        this above are main three and also we have two more little o and little omega.


      SPACE COMPLEXITY or Auxiliury space

      Auxiliury space: is the extra space or temporary space used by algorithm.

      Space Complexity: of an algo is total sapce taken by the algorithm with respect to the input size. space complexity include both auxiliury space used by input.





     */




}

