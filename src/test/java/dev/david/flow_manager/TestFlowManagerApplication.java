package dev.david.flow_manager;

import org.springframework.boot.SpringApplication;

public class TestFlowManagerApplication {

	public static void main(String[] args) {
		SpringApplication.from(FlowManagerApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
