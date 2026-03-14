package com;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeConfig {

	@Bean
	public Scanner scannerBean1()
	{
		return new Scanner(System.in);
	}
	
	public Scanner scannerBean2()
	{
		return new Scanner(System.in);
	}
}
