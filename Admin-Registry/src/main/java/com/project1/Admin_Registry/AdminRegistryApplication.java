package com.project1.Admin_Registry;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAdminServer
public class AdminRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdminRegistryApplication.class, args);
	}

}
