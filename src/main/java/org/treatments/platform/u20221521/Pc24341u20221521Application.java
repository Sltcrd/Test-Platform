package org.treatments.platform.u20221521;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Treatments Platform Application
 * Main entry point for the Open Treatment Platform application
 * @author Antonio Rodrigo Duran Diaz
 */
@EnableJpaAuditing
@SpringBootApplication
public class Pc24341u20221521Application {

	public static void main(String[] args) {
		SpringApplication.run(Pc24341u20221521Application.class, args);
	}

}
