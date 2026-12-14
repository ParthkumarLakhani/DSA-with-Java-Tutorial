package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		int[] ary = {0,2,7,9,11,15};
		int target = 9;

		DsaApplication dsa = new DsaApplication();

		int[] arr = dsa.twoSum(ary, target);

		System.out.println("max num is " + Arrays.toString(arr));

	}

	// ascending order (sorted)
	public int[] twoSum(int[] ary, int target) {

		int max = ary[0] + ary[1];
		int[] newAry = new int[2];

//		for (int i = 0; i < ary.length; i++) {
//			for (int j = i+1; j < ary.length; j++) {
//
//				if(i == j){
//					continue;
//				}
//				int sum = ary[i] + ary[j];
//				if(sum <= target){
//					if(max <= sum){
//						max = sum;
//						System.out.println("max num is " + i + " " + j);
//
//						newAry[0] = i+1;
//						newAry[1] = j+1;
//
//					}
//				}
//
//			}
//		}

		// n^2 time



		//binary

		//binary

		int start = 0;
		int end = ary.length - 1;

		while(start<=end){
			/*
			case 1: mid is greater than target
			case 2: mid is less than or equal target
			 */
		}

		int mid = (start + end) / 2;



		return newAry;
	}
}
