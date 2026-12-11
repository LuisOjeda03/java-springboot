package com.luis.curso.springboot.app.interceptor.springboot_interceptor;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    private HandlerInterceptor timeInterceptor;

    public MvcConfig(@Qualifier("timeInterceptor") HandlerInterceptor timeInterceptor){
        this.timeInterceptor = timeInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(timeInterceptor);

        // Para incluir rutas al interceptor:
        // registry.addInterceptor(timeInterceptor).addPathPatterns("/app/bar", "/app/foo");

        // Para excluir rutas:
        // registry.addInterceptor(timeInterceptor).excludePathPatterns("/app/bar", "/app/foo");

        // Nota: para incluir todo dentro de una ruta usar **:
        // registry.addInterceptor(timeInterceptor).excludePathPatterns("/app/**");
    }
}
