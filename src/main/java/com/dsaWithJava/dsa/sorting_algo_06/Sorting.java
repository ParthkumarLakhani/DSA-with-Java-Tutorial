package com.dsaWithJava.dsa.sorting_algo_06;

public class Sorting {
    /*
     Bubble sort

     time complexity
     best case : n
     worst case : n^2

     space
     1
     */

    public static void bubbleSort(int[] ary){

        boolean swapped;

        //run the step n-1 times
        for (int i = 0; i < ary.length; i++) {
            swapped = false;
            // for each step, max item will come at the last respective index
            for (int j = 1; j < ary.length - i; j++) {
                //swap if the item is smaller than the previous item
                if(ary[j-1] > ary[j]){
                    int temp = ary[j-1];
                    ary[j-1] = ary[j];
                    ary[j] = temp;
                    swapped=true;
                }
            }

            //if you did not swap for a particular value of i, it means the array is sorted hence stop the program
            if(!swapped){
                break;
            }
        }

    }

}
