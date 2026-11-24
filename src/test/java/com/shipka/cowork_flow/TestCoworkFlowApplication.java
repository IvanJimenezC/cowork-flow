package com.shipka.cowork_flow;

import org.springframework.boot.SpringApplication;

public class TestCoworkFlowApplication {

	public static void main(String[] args) {
		SpringApplication.from(CoworkFlowApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
