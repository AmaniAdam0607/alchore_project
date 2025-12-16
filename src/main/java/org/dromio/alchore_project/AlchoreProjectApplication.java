package org.dromio.alchore_project;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Theme("alchore")
@SpringBootApplication
public class AlchoreProjectApplication implements AppShellConfigurator  {
	public static void main(String[] args) {
		SpringApplication.run(AlchoreProjectApplication.class, args);
	}
}
