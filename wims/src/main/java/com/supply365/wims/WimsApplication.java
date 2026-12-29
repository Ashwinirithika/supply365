package com.supply365.wims;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan({
		"com.supply365.wims",
		"com.supply365.common"
})

@SpringBootApplication
public class WimsApplication {

	public static void main(String[] args) {

		SpringApplication.run(WimsApplication.class, args);
	}

}
