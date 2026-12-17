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

}
