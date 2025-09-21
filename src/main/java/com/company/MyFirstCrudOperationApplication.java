  package com.company;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

@SpringBootApplication
public class MyFirstCrudOperationApplication {

	public static void main(String[] args) {


		SpringApplication.run(MyFirstCrudOperationApplication.class, args);

		System.out.println("This Project is created pooja");

		System.err.println("Welcome to developer portal,  Today date is"  + LocalDateTime.now());





}

}




