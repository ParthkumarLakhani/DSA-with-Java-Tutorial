package com.dsaWithJava.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		DsaApplication dsa = new DsaApplication();

		int[] ary = { -2, -1, 0, 1, 3, 44, 55, 66, 88, 99, 100, 110, 101, 990, 1000 };
//		int[] ary = {111,99,88,77,66,55,44,33,22,11,1};
		int target = 999;

		System.out.println(dsa.binarySearch(ary,target));
	}

	//ceiling num ->  smallest element in array greater or equal to target element
	public int binarySearch(int[] ary, int target){

		int firstPointer = 0;
		int lastPointer = ary.length - 1;

		while(firstPointer<=lastPointer){
			int middlePointer = (firstPointer + lastPointer) / 2;

			if(ary[middlePointer] > target){
				lastPointer = middlePointer - 1;
			}
			if(ary[middlePointer] <= target){
				firstPointer = middlePointer + 1;
			}
			if (ary[middlePointer] == target){
				System.out.println("Target and middlePointer match");
				break;
			}
		}

		return -1;
	}

}
