package dev.hazoe.config;

import dev.hazoe.Alien;
import dev.hazoe.Computer;
import dev.hazoe.Desktop;
import dev.hazoe.Laptop;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {
    @Bean
    public Desktop desktop() {
        return new Desktop();
    }


    @Bean
    @Primary
    public Laptop laptop() {
        return new Laptop();
    }

    @Bean
    public Alien alien1(@Qualifier("desktop") Computer computer){ //explicit designation
        Alien obj = new Alien();
        obj.setAge(25);
        obj.setCom(computer);
        return obj;
    }

    @Bean
    public Alien alien2(Computer computer){ //priority primary
        Alien obj = new Alien();
        obj.setAge(28);
        obj.setCom(computer);
        return obj;
    }
}
