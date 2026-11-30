package com.luis.curso.springboot.webapp.springboot_webapp;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration 
@PropertySources({
	@PropertySource(value="classpath:values.properties", encoding = "UTF-8"),
	// @PropertySource("classpath:values.properties")
})
public class ValuesConfig {

}
