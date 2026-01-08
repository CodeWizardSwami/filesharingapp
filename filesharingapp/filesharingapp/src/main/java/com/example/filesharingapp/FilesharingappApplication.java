package com.example.filesharingapp;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@ComponentScan(basePackages ="com.example.filesharingapp")
public class FilesharingappApplication {

	public static void main(String[] args) {
		SpringApplication.run(FilesharingappApplication.class, args);
	}

}
