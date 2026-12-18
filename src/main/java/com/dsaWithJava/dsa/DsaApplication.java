package com.dsaWithJava.dsa;

import com.dsaWithJava.dsa.recursion_08.Recursion;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		int[] nums = {7,8,9,10,11,12};

		long sum = Recursion.fibonacci(50);
		System.out.println(sum);
	}
}
