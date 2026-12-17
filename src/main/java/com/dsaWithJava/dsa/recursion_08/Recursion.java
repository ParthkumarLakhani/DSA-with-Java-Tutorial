package com.dsaWithJava.dsa.recursion_08;

public class Recursion {

    //recursion call
    // function call over again and again itself
    public static int factorial(int n){
        if(n == 1){
            return 1;
        }
        return n*factorial(n-1);
    }

    //why recursion ?
    //it helps us to solving bigger n complex problem in a simple way.
    //you can convert any recursion solution to iteration(loops) and vice versa.
    //space complexity is not constant bcz of recursive call.
    // chaining of recursive call called recursive(recursion) tree.

    //fibonacci
    //0 1 1 2 3 5 8 13 21 34...
    public static int fibonacci(int n){
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return fibonacci(n-1)+fibonacci(n-2);
    }

    /* how to understand n approach a problem
    Identify if you can break down problem with smaller problem
    write the recurrence relation if needed
    draw the recursive tree
    about the tree
            see the flow the function , how they are getting in stack
            identify and focus on left tree calls and right tree calls
            draw the tree and pointer again and again using pen and paper
            use a dubber to see the flow


     */


}
