package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner setupDefaultAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			// Check if any users exist; if not, create a default admin
			if (userRepository.count() == 0) {
				String rawPassword = "adminPassword123";
				String hashedAnswer = passwordEncoder.encode(rawPassword);

				User admin = new User("admin", hashedAnswer, "ROLE_ADMIN");
				userRepository.save(admin);

				System.out.println("==================================================");
				System.out.println("Default admin created successfully!");
				System.out.println("Username: admin");
				System.out.println("Password: adminPassword123");
				System.out.println("==================================================");
			}
		};
	}
}
