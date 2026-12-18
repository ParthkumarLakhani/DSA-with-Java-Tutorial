package com.dsaWithJava.dsa;

import com.dsaWithJava.dsa.recursion_08.Recursion;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;

@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		int[] nums = {7,8,9,10,11,12};

		greeting();
	}

	public static void greeting() {

		int num = 154;

		// num ==>  quotient * dividend + reminder

		while (0<num){
			num = num / 10;
			int reminder = num % 10;
			int newnum = reminder * 10 + num;
			System.out.println(newnum);
		}





		System.out.println();
	}
}
