package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		DsaApplication dsa = new DsaApplication();

		int[] ary = {1,2,3,4,5};
		int target = 2;

		int ans = dsa.splitArray(ary,target);
		System.out.println(ans);

	}

	public int splitArray(int[] nums, int k) {

		int start = 0;
		int end = 0;

		for (int i = 0; i < nums.length; i++) {
			start = Math.max(start,nums[i]); // in the end of the loop this will contain max item from the ary.
			end += nums[i];
		}

		// binary search
		while (start<end){
			//try ad the middle as potential ans
			int mid  = start + (end - start) / 2;

			//calculate how many pieces you can divide this in with this max sum
			int sum = 0;
			int piece = 1;

			for(int num: nums){
				if(sum+num>mid){
					// you cannot add this in this subarray, make new one
					// say you add this num in new subarray, then sum = new
					sum = num;
					piece++;
				}else {
					sum += num;
				}
			}

			if(piece >k){
				start = mid + 1;
			}else {
				end = mid;
			}

		}

		return end; // here both start == end

	}
}
