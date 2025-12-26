package dev.hazoe.config;

import dev.hazoe.Alien;
import dev.hazoe.Computer;
import dev.hazoe.Desktop;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Desktop desktop() {
        return new Desktop();
    }

    @Bean
    public Alien alien(Computer computer){ //auto wire with Bean (laptop or desktop), only in case there is one type.
        Alien obj = new Alien();
        obj.setAge(25);
        obj.setCom(computer);
        return obj;
    }
}
