package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		DsaApplication dsa = new DsaApplication();

		int[] ary = {4,5,6,7,0,1,2};
		int target = 3;

	}
}
