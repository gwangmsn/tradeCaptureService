package com.example.instructions;

import org.springframework.boot.SpringApplication;

public class TestInstructionsCaptureApplication {

	public static void main(String[] args) {
		SpringApplication.from(InstructionsCaptureApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
