package Vahicle.Management.Vehicle.IMPLService;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@Component
public class Something {

    public Something(){
        System.err.println("Class Loaded Using Something ");
    }

    @Bean
    public String  getdetail (){
      return " there is no one can beat me ";
    }

}
