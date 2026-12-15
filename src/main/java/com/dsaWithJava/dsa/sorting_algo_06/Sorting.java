package com.dsaWithJava.dsa.sorting_algo_06;

import java.util.Arrays;

public class Sorting {

    /*
        Bubble Sort repeatedly compares two adjacent elements
        and swaps them if they are in the wrong order.

        Steps:
        1. Start from the first element of the array.
        2. Compare the current element with the next element.
        3. If the current element is greater than the next element,
           swap them (for ascending order).
        4. Move to the next pair of adjacent elements.
        5. Repeat until the end of the array.
        6. After each pass, the largest unsorted element moves
           to its correct position at the end.
        7. Repeat the process until the array is sorted.

        Time Complexity:
            Best Case: O(n)       (when array is already sorted and optimized with a swap flag)
            Average Case: O(n²)
            Worst Case: O(n²)     (when array is in reverse order)

        Space Complexity:
            O(1)                  (In-place sorting)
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


    /*
        Working on sorting array [Ascending / Descending]

        Selection Sort repeatedly finds the smallest element(or largest element) from the unsorted portion of the array and places it at its correct position.

        Steps:
        1. Start from the first element of the array.
        2. Assume the current element is the smallest element.
        3. Compare it with all remaining elements in the array.
        4. If a smaller element is found, update the minimum index.
        5. After completing the iteration, swap the smallest
           element with the current element.
        6. Move to the next position.
        7. Repeat the process until the array is sorted.

        Time Complexity:
            Best Case: O(n²)
            Average Case: O(n²)
            Worst Case: O(n²)

        Space Complexity:
            O(1) (In-place sorting)
    */
    public static void selectionSort(int[] ary){
        for (int i = 0; i < ary.length; i++) {
            //find the max element in the remaining array and swapp with correct index
            int last = ary.length - i -1;
            int maxIndex = getMaxIndex(ary, 0, last);
            swapped(ary, maxIndex, last);
        }
    }

    private static int getMaxIndex(int[] ary, int start, int end) {
        int max = start;

        for (int i = start; i <= end; i++) {
            if(ary[max] < ary[i]){
                max = i;
            }
        }

        return max;
    }

    public static void swapped(int[] ary, int first, int second){
        int temp = ary[first];
        ary[first] = ary[second];
        ary[second]= temp;
    }


    // MOST IMPORTANT
    /*
        Cyclic Sort is used when an array contains numbers in a specific range, generally from 1 to N or from 0 to N-1.

        It places every element at its correct index.

        For numbers from 1 to N:
            Correct Index = arr[i] - 1

        For numbers from 0 to N-1:
            Correct Index = arr[i]

        Steps:
        1. Start from index 0.
        2. Find the correct index of the current element.
        3. If the current element is already at its correct
           position, move to the next index.
        4. Otherwise, swap the current element with the
           element at its correct index.
        5. Do not increment the index after swapping.
           Check the new element at the same index.
        6. Repeat until the entire array is sorted.

        Time Complexity:
            Best Case: O(n)
            Average Case: O(n)
            Worst Case: O(n)

        Space Complexity:
            O(1) (In-place sorting)

        Important:
            Works best when elements are integers in a
            known, continuous range with no duplicates.
    */

//    public static void cyclicSort(int[] ary){
//        for (int i = 0; i < ary.length; i++) {
//           recursionFun(ary,i);
//        }
//        System.out.println(Arrays.toString(ary));
//    }
    public static void cyclicSort(int[] ary) {
        for (int i = 0; i < ary.length; ) {
            if (i != ary[i] - 1) {
                swapped(ary, i, ary[i] - 1);
            } else {
                i++;
            }
        }
        System.out.println(Arrays.toString(ary));
    }

    //recursion --> this fun create bcz to know checking index in right position or not
    public static void recursionFun(int[] ary, int first){
        if(first != ary[first] - 1){
            swapped(ary,first,ary[first] - 1);
            recursionFun(ary,first);
        }
    }


}
