package config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration 
@ComponentScan(basePackages = {"JavaBeans"})
//or
//ComponentScan(basePackagesClasses = {Car.class})
public class AppConfig {

}
