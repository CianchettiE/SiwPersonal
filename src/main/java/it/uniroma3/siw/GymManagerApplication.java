package it.uniroma3.siw;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GymManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(GymManagerApplication.class, args);
	}

}













/*package it.uniroma3.siw;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GymManagerApplication {

	public static void main(String[] args) {
		loadEnv();
		SpringApplication.run(GymManagerApplication.class, args);
	}

	private static void loadEnv() {
		File envFile = new File(".env");
		if (envFile.exists()) {
			try {
				Files.lines(envFile.toPath())
						.filter(line -> !line.trim().isEmpty() && !line.trim().startsWith("#"))
						.forEach(line -> {
							String[] parts = line.split("=", 2);
							if (parts.length == 2) {
								String key = parts[0].trim();
								String value = parts[1].trim();
								// Set as system property if not already set
								if (System.getProperty(key) == null) {
									System.setProperty(key, value);
								}
							}
						});
				System.out.println("Loaded environment variables from .env file");
			} catch (IOException e) {
				System.err.println("Failed to load .env file: " + e.getMessage());
			}
		}
	}
}*/
