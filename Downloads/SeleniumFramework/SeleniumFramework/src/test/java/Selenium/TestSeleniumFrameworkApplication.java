package Selenium;

import org.springframework.boot.SpringApplication;

public class TestSeleniumFrameworkApplication {

	public static void main(String[] args) {
		SpringApplication.from(SeleniumFrameworkApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
