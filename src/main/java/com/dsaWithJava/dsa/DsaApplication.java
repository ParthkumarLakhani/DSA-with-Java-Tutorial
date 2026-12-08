package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		DsaApplication dsa = new DsaApplication();

		int[] ary = {0,5,3,1};
		int target = 1;

		int ans = dsa.findInMountainArray(target,ary);
		System.out.println(ans);
	}

	public int findInMountainArray(int target, int[] mountainArr) {

		int peakElement = peakIndexInMountainArray(mountainArr);
		int firstElement = binarySearchOrderAgonist(mountainArr,target,0,peakElement);

		if(firstElement != -1){
			return firstElement;
		}

		return  binarySearchOrderAgonist(mountainArr,target,peakElement+1,mountainArr.length -1);
	}
	//LeetCode 852 -> log n
	public int peakIndexInMountainArray(int[] arr) {

		int start = 0;
		int end = arr.length - 1;

		while (start<end){
			// here mid might be an ans but also we have to check condition
			int mid = (start + end) / 2;

			if(arr[mid] > arr[mid+1]){
				//which means you are in desc, this may be the ans but look at left
				//this is why end != mid - 1
				end = mid;
			}else {
				//you are in asc part of ary, bcz we know that mid + 1 > mid
				start = mid + 1;
			}
		}

		/*
		in the end, start == end and pointing to the largest number because of the 2 checks above
		start and end are always trying to find max element in the above 2 checks
		hence, when they are pointing to just one element, that is the max one because that is what the checks say

		more elaboration: at every point of time for start and end, they have the best possible answer till that time
		and if we are saying that only one item is remaining,  hence cuz of above line that is the best possible answer.
		 */
		//you can return start or end cuz both are equal
		return start;
	}


	public int binarySearchOrderAgonist(int[] ary, int target, int start, int end){

		boolean isAsc = ary[start] < ary[end];

		while (start <= end){
			int mid = start + ( end - start) / 2;

			if(target == ary[mid]){
				return mid;
			}

			if(isAsc){
				if(ary[mid] > target){
					end = mid - 1;
				} else if (ary[mid] < target) {
					start = mid + 1;
				}
			}else {
				if(ary[mid] > target){
					start = mid + 1;
				} else if (ary[mid] < target) {
					end = mid - 1;
				}
			}

		}

		return -1;
	}



}
