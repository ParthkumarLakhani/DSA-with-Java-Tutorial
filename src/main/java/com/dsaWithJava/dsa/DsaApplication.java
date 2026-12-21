package com.dsaWithJava.dsa;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaApplication.class, args);

		greeting();
	}

	public static void greeting() {
		try{




		}catch (RuntimeException e){
			System.out.println("RuntimeException: "+e.getMessage());
		}

	}
}
