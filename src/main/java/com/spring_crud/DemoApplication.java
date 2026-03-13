package com.spring_crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

                                                                              //base package,                          ,  based on the dependency it will build all
@SpringBootApplication               // it is having all these annotations like @ComponentScan,@SpringBootConfiguration,@EnableAutoConfiguration

public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
