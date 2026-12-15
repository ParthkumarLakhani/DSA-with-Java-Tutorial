package com.dsaWithJava.dsa.sorting_algo_06.SortingProblems;

import java.util.Arrays;

public class SortingProblems {

    //LeetCode 268
    public void missingNumber(int[] ary) {
        int i = 0;
        for (; i < ary.length;) {
            if (i != ary[i] && ary[i] < ary.length) {
                    swapped(ary, i, ary[i]);
            } else {
                i++;
            }
        }

        for (int j = 0; j < ary.length; j++) {
            if(j != ary[j] ){
                System.out.println(j);
                break;
            }
        }
    }

    public void swapped(int[] ary, int first, int second){
            int temp = ary[first];
            ary[first] = ary[second];
            ary[second]= temp;
    }

}


