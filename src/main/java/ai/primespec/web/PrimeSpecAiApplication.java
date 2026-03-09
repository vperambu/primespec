
package ai.primespec.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class PrimeSpecAiApplication {
    public static void main(String[] args) {
        SpringApplication.run(PrimeSpecAiApplication.class, args);
    }
}
