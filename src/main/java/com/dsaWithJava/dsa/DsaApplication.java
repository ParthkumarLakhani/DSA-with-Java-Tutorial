package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		int[] nums = {3,3,3,3,3};

	}

	public static void swapped(int[] nums, int first, int second){
		int temp = nums[second];
		nums[second] = nums[first];
		nums[first] = temp;
	}
}
