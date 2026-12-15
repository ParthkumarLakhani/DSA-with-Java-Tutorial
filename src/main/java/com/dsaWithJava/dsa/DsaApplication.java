package com.dsaWithJava.dsa;

import com.dsaWithJava.dsa.sorting_algo_06.Sorting;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		int[] ary = {3,4,5,1,2};
		Sorting.cyclicSort(ary);
	}
}
