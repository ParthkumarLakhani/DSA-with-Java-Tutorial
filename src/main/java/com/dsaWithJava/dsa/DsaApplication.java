package com.dsaWithJava.dsa;
import com.dsaWithJava.dsa.bitwise_number_math_10.BitWiseNumberMath;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		int[] nums = {2,3,4,1,2,1,3,6,4};

		greeting();

		BitWiseNumberMath b = new BitWiseNumberMath();

		System.out.println(b.ithBit(3,1));
	}

	public static void greeting() {
		try{




		}catch (RuntimeException e){
			System.out.println("RuntimeException: "+e.getMessage());
		}

	}
}
