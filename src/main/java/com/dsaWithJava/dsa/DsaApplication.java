package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number: ");
		int number = sc.nextInt();

		DsaApplication dsa = new DsaApplication();
		System.out.println(dsa.isCompositeNumber(number));

		sc.close();
	}

	public boolean isCompositeNumber(int number){
		/* What is composite number ?
		it has more than two factor. + integer and greater than one
		*/


	}

}
