package com.groupsix.projectgroupsix;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Slf4j
@SpringBootApplication
//@ServletComponentScan
public class ProjectGroupSixApplication implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedOrigins("http://localhost:7070").allowCredentials(true)
                .allowedHeaders("*").allowedMethods("*");
    }
    public static void main(String[] args) {
        SpringApplication.run(ProjectGroupSixApplication.class, args);
    }

}
