package dev.xin.demo_todo_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import static org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO;

@SpringBootApplication
@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO) // secure your JSON structure in pageable
public class DemoTodoAppApplication {
	/**
	 * TODO
	 * add user login using auth0 or 2
	 * in future try to add phantom token pattern after adding auth2 and login page
	 */
	public static void main(String[] args) {
		SpringApplication.run(DemoTodoAppApplication.class, args);
	}

}
