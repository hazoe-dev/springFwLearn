package dev.hazoe.config;

import dev.hazoe.Desktop;
import dev.hazoe.Laptop;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Desktop desktop() {
        return new Desktop();
    }

    //explicit valid name with name list in @Bean
    @Bean(name = {"Beast", "computer1","lap","laptop1"})
    public Laptop laptop() {
        return new Laptop();
    }
}
