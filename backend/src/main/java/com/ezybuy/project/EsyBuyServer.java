package com.ezybuy.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;


@SpringBootApplication
@EnableConfigurationProperties({
    com.ezybuy.project.utils.FileUploadProperties.class
})
public class EsyBuyServer {

	public static void main(String[] args) {
		SpringApplication.run(EsyBuyServer.class, args);
	}

}
