package com.erhemunerar;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableAutoConfiguration
@EntityScan("com.erhemunerar.domain")
@EnableJpaRepositories(basePackages = {"com.erhemunerar.repository"})
public class ERHemunerarApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ERHemunerarApplication.class, args);

	}

	@Override
	public void run(String... arg) throws Exception {

		//storageService.deleteAll();
		//storageService.init();
	}
}
