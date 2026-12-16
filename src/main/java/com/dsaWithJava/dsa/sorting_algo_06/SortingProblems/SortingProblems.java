package com.dsaWithJava.dsa.sorting_algo_06.SortingProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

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


    //LeetCode 448
    public List<Integer> findDisappearedNumbers(int[] nums) {

        int i = 0;

        while (i<nums.length){
            if(nums[i] != nums[nums[i] - 1]){
                swapped(nums, i, nums[i] - 1);
            }else {
                i++;
            }
        }

        System.out.println(Arrays.toString(nums));

        List<Integer> newList = new ArrayList<>();

        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != j+1){
                newList.add(j+1);
            }
        }

        return newList;
    }


    //LeetCode 287
    public int findDuplicate(int[] nums) {

        int i = 0;
        for (; i < nums.length;) {
            if (i != nums[i] - 1){
                if(nums[i] == nums[nums[i]-1]){
                    break;
                }else {
                    swapped(nums,i,nums[i] - 1);
                }
            }else {
                i++;
            }
        }

        return nums[i];
    }


    // LeetCode 442
    public List<Integer> findDuplicates(int[] nums) {

        List<Integer> list = new ArrayList<>();

        int i = 0;
        for (; i < nums.length;) {
            if( i != nums[i] - 1){
                if( nums[i] ==  nums[nums[i]-1] ){
                    i++;
                }else {
                    swapped(nums,i, nums[i] - 1);
                }
            }else {
                i++;
            }
        }


        for (int j = 0; j < nums.length; j++) {
            if(j != nums[j]-1){
                list.add(nums[j] );
            }
        }

        list.sort(Comparator.naturalOrder());

        return list;
    }


    //LeetCode 645
    public int[] findErrorNums(int[] nums) {
        int i = 0;
        for (; i < nums.length;) {
            if(i != nums[i] -1){
                if(nums[i] == nums[nums[i] - 1]){
                    i++;
                }else {
                    swapped(nums,i,nums[i]-1);
                }
            }else {
                i++;
            }
        }

        int[] newNum = new int[2];

        for (int j = 0; j < nums.length; j++) {
            if(j != nums[j]-1){
                newNum[0]=nums[j];
                newNum[1]= j+1;
            }
        }


        return newNum;
    }


    //LeetCode 41
    public int firstMissingPositive(int[] nums) {
        int i = 0;

        for (;i<nums.length;){
            if(nums[i] > 0 && nums[i] <= nums.length && nums[i] != nums[nums[i] -1]){
                swapped(nums,i,nums[i] -1);
            }else {
                i++;
            }
        }

        System.out.println(Arrays.toString(nums));

        int j = 0;
        for (; j < nums.length; j++) {
            if (j+1 != nums[j]){
                return j+1;
            }
        }

        return nums.length+1;
    }

}


