package com.valesz.flexly;

import org.springframework.boot.SpringApplication;

public class TestFlexlyApplication {

	public static void main(String[] args) {
		SpringApplication.from(FlexlyApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
