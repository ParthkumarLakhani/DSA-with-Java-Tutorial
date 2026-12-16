package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		int[] nums = {7,8,9,11,12};

	}

	public static void swapped(int[] ary, int first, int second){
		int temp = ary[first];
		ary[first] = ary[second];
		ary[second]= temp;
	}

}
