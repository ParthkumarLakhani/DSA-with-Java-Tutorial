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

    //Recursive Algorithm
    /*
    Space complexity = Height of tree (path)  ->(O(N)) why bcz these (height of tree) all are at same time.
     */

    /* Two Type of Recursion
    1. Linear Recursion  ex: f(n) = f(n-1) + f(n-2)
    2. Divide n Conquer  ex: f(n) = f(n/2) + O(1)
     */

    /* 2. Divide n Conquer recurrences
    How to identify weather is divide n conquer recurrence or not ?
        using form
        T(n) = aT(n/b)+f(n)
                          Where:
                            Symbol	       Meaning
                             T(n)	    Time required for input size n
                             a	        Number of recursive subproblems
                             n/b	    Size of each subproblem
                             f(n)	    Work outside recursive calls (divide + combine)
                             b	        Factor by which input size is reduced

        For example:
            T(n) = 2T(n/2)+O(n)

            This means:
                - Divide the problem into 2 subproblems.
                - Each subproblem has size n/2.
                - Spend O(n) time dividing and combining.

        3. How to identify a Divide and Conquer recurrence?
        Ask these three questions:
            Question 1: Does the algorithm call itself recursively?
            Question 2: Does it create smaller subproblems?
            Question 3: Does it solve multiple subproblems and combine their results (or otherwise perform work around the recursive calls)?


        If these characteristics are present, it is a Divide and Conquer approach.
        Not every recursive algorithm is Divide and Conquer.


        How to actually solve to get complexity.
        easy way:
            Akara Bazzi formula (divide n conquer)

            Step 1: Find the value of p
                    Σ (aᵢ × bᵢᵖ) = 1

                    Expanded form:
                        a₁b₁ᵖ + a₂b₂ᵖ + ... + aₖbₖᵖ = 1
                Find the positive value of p that satisfies this equation.

            Step 2: Apply the integral formula

                T(x) = Θ [ xᵖ × (1 + ∫₁ˣ (g(u) / uᵖ⁺¹) du) ]

                Where:
                    p = Value calculated in Step 1.
                    g(u) = Non-recursive work expressed as a function of u.
                    u = Integration variable.
                    Θ = Asymptotic tight bound.
                    The final result gives the time complexity.


            4. Solved Example

                T(n) = T(n/2) + T(n/3) + n

            Step 1: Identify the values
                    a₁ = 1
                    b₁ = 1/2

                    a₂ = 1
                    b₂ = 1/3

                    g(n) = n

            Step 2: Find p
                    Apply:
                        Σ (aᵢ × bᵢᵖ) = 1

                    Substitute the values:
                        (1/2)ᵖ + (1/3)ᵖ = 1

                    Solving numerically:
                        p ≈ 0.788

            Step 3: Apply the integral formula

                T(n) = Θ [ nᵖ × (1 + ∫₁ⁿ (u / uᵖ⁺¹) du) ]

            Simplify:
                T(n) = Θ [ nᵖ × (1 + ∫₁ⁿ u⁻ᵖ du) ]

            Integrate:
                T(n) = Θ [ nᵖ × (1 + (n¹⁻ᵖ - 1)/(1-p)) ]


            Since p < 1:

            T(n) = Θ(nᵖ × n¹⁻ᵖ)

            T(n) = Θ(n)

            Final Answer: Θ(n)



            second ex: T(n) = T(n/2) + 1;

                    a1 = 1
                    b1 = 1/2

                    g(n) = 1

            find  p
                (1/2)^p = 1

                p = 0

             Used Formula:
                   T(n) = Θ [ nᵖ × (1 + ∫₁ⁿ (u / uᵖ⁺¹) du) ]

                   T(n) = Θ [ 1 × (1 + ∫₁ⁿ (1 / u) du) ]

                   T(n) = Θ [ 1 + [ logU]₁ⁿ ]

                   T(n) = Θ [ 1 + ( logN + log1) ]

                   T(n) = Θ [ 1 + logN]

                   T(n) = Θ (logN)




        ** When if you can't find p then

           when p < power of ( g(n)) then
           ans = g(n).

           no need to integration.

        */

    /* 1. Linear Recursion

    what is the form of linear recurrences ?
        T(n) = T(n-c)+f(n)
            or
        T(n) = a1T(n-1) + a2T(n-2) + a3T(n-3) +....+akT(n-k) + f(n)

        Where:
            Variable	            Meaning
            T(n)	            Time complexity for input size n
            T(n-c)	            One recursive call with a smaller input
            c	                Constant amount by which input size decreases
            f(n)	            Work performed outside the recursive call
          a1,a2,..,ak           Constant coefficients
            k                   Order of recurrence

            Usually, c is a positive constant.


        How to actually solve to get complexity.

        solution for fibonacci no. f(n) = f(n-1) + f(n-2)

        step 1: put f(n) = α^n fof some α(alpha) constant

        ==> α^n = α^n-1 + α^n-2
        ==> α^n - α^n-1 - α^n-2 = 0
        ==> α^2 - α - 1 = 0  divide with α^n-2.  1/α^-1  = α

        Using the quadratic formula:(roots)
            α = (1 ± √5) / 2
            hence,
                α1 = (1 + √5) / 2
                   ≈ 1.618
                α2 = (1 - √5) / 2
                   ≈ -0.618

        Step 2: f(n) = c1α1^n + c2α2^n +.... is a solution
                       which is equal to f(n-1) + f(n-2)

                 f(n) = c1((1 + √5) / 2)^n + c2((1 - √5) / 2)^n
                      = c1(1.618)^n + c2(-0.618)^n

                 The dominant root is 1.618.
                 Therefore:
                    T(n) = Θ(1.618^n)


        this is by kunal
        step 3 : is fact. means   no. of roots = no. of answer you have already
                 here, we have 2 roots α1 n α2.
                 hence, we should have two answer. ye we have.


        Recursive Fibonacci:
                Θ(1.618^n)

            It is also commonly expressed as:
                O(2^n)

            Note: O(2^n) is a valid upper bound, but Θ(1.618^n) is the tighter bound.



        Example:
            Q: Equal Roots
                f(n) = 2f(n-1) + f(n-2);

                f(n) = α^n

                ==> α^n = 2.α^n-1 + α^n-2
                ==> α^n - 2.α^n-1 - α^n-2 = 0    divide with  α^n-2 both side
                ==> α^2 - 2.α + 1 = 0    divide with  α^n-2 both side
                ==> α = 1     here double root

             In general case:
                    if α repeted r times then,
                        α^n, nα^n, n^2 α^n,...n^r-1.α^n        are all soulyion to the reccurence

             we know that the no of roots are two, i know there should be two roots but i'm getting only one roots. so other extra roots are getting from above case bcz these are also solutions.


             Hence, i can take two roots as: 1 , nα^n

             f(n) = c1.(α^n) + c2.(nα^n)
                  = c1 + c2.n

             f(0) = 0 and f(1) = 1

             therefore, f(0) = 0 = c1
                    and f(1) = 1 = c1 + c2
                               c2 = 1


             f(n) = n

             so,the time complexity is O(N).



           There is two type of function linear recurrences
            homogenous: recurrence relation does not have other function. like g(x)
                        ex: f(n) = f(n-1) + f(n-2)     is homogemous equation

            and non-homogeneous: when there is extra function is there it is called non-homogeneous
                    ex: f(n) = a1.f(n-1) + a2.f(n-2) + ... + ad.f(n-d) + g(x)

                Then how to solve this ?
                step 1. replace g(n) by 0 and solve usually.
                   ex: f(n) = 4 f(n-1) + 3^n     and       f(x) = 1.

                       f(n) = 4.f(n-1) + 0              put 3^n = 0
                       α^n = 4. α^n-1
                       α^n - 4. α^n-1 = 0               divide with α^n-1
                       α - 4 = 0
                       α = 4

                   homogenoues solution is
                    f(n) = c1.α^n
                    f(n) = c1.4^n

                step 2. Take g(n) on one side and find particular solutions
                    f(n) - 4.f(n-1) = 3^n

                    here we need to guess something similar to g(n).
                        if here g(n) = n^2 ,then guess a polynomial of degree 2.

                        here my guess, f(n) =  c.3^n

                    c.3^n - 4.c.3^n-1 = 3^n
                    c = -3

                    so, Particular solution is, pu c value in f(n) =  c.3^n
                        f(n) = -3^n+1

                step 3. (general soultions) add both solution together
                        f(n) = c1.4^n + (-3^n+1)
                                                    we know f(1) = 1
                             c1.4 - 3^2 = 1
                             c1 = 5/2


                        f(n) = 5/2 4^n - 3^n+1




                 Q. How do we guess a particular solutions ??
                    1. If g(n) is exponential, guess of same type
                        ex: g(n) = 2^n + 3^n
                        guess: f(n) = a2^n +  b3^n

                    2. If g(n) polynomial, then guess of same degree
                        ex: g(n) = n^2 - 1
                        guess: f(n) = an^2 + bn + c

                        ex: g(n) = 2^n + n
                        guess: f(n) = a2^n + bn + c


                     Now let'say you guess f(n) = a.2^n  and if fails, then try with (an + b).2^n and if also fails then add degree like (an^2 + bn + c).2^n .... keep trying

     */




}

