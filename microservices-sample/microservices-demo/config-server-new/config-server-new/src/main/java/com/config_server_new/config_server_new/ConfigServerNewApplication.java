package com.config_server_new.config_server_new;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;


@EnableConfigServer

@SpringBootApplication
public class ConfigServerNewApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigServerNewApplication.class, args);
	}

}
