package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		int[] nums = {1,2,2,4};
		/*
		i = 7  and val = 7
		7,3,2,4,8,2,3,1
		3,3,2,4,8,2,7,1
		2,3,3,4,8,2,7,1
		3,2,3,4,8,2,7,1
		3,2,3,4,1,2,7,8
		1,2,3,4,3,2,7,8
		1,2,3,4,3,2,7,8
		 */


	}



	public static void swapped(int[] ary, int first, int second){
		int temp = ary[first];
		ary[first] = ary[second];
		ary[second]= temp;
	}

}
