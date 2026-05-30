package com.example.module1.hw.tutorials1;

import com.example.module1.hw.tutorials1.Bakery.Toppings.Bakers.CakeBaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Tutorials1Application implements CommandLineRunner {
	@Autowired
	CakeBaker cakeBaker;
	public static void main(String[] args) {
		SpringApplication.run(Tutorials1Application.class, args);

	}

	public void run(String... args) throws Exception {

		cakeBaker.bakecake();
	}
}
