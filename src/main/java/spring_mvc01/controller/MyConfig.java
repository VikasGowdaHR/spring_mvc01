package spring_mvc01.controller;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ModelAndView;

@Configuration
@ComponentScan(basePackages = "spring_mvc01.controller,spring_mvc01.dao")
public class MyConfig {
	@Bean
	ModelAndView Donkey() {
		return new ModelAndView();
	}
}
