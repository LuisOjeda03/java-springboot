package com.luis.curso.springboot.calendar.interceptor.springboot_horario;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    private HandlerInterceptor calendar;

    public MvcConfig(@Qualifier("calendarInterceptor") HandlerInterceptor calendar){
        this.calendar = calendar;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) 
    {
        registry.addInterceptor(calendar).addPathPatterns("/foo");
    }
    
}
