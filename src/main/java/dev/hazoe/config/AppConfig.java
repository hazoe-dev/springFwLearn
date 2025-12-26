package dev.hazoe.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("dev.hazoe") // declare to Spring framework to add beans outside of this class
public class AppConfig {

}
