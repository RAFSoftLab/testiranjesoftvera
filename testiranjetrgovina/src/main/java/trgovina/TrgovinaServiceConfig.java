package trgovina;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TrgovinaServiceConfig {
	

    
	@Bean
    public String inventarServiceBaseUrl() {
       return "http://localhost:8081";
    }
	
	@Bean
    public String kupacServiceBaseUrl() {
       return "http://localhost:8082";
    }
	
	@Bean
    public String lojalnostServiceBaseUrl() {
       return "http://localhost:8084";
    }
	

}
