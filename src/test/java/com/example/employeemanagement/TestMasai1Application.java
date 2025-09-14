package com.example.employeemanagement;

import org.springframework.boot.SpringApplication;

public class TestMasai1Application {

	public static void main(String[] args) {
		SpringApplication.from(Masai1Application::main).with(TestcontainersConfiguration.class).run(args);
	}

}
