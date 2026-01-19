package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import JavaBeans.Demo;



@Configuration 
@ComponentScan(basePackages = {"JavaBeans"})
//or
//ComponentScan(basePackagesClasses = {Car.class})
public class AppConfig {

	@Bean
	@Scope("prototype")
//	Singleton: One shared bean instance per Spring container (default scope).
//	Prototype: A new bean instance is created every time it’s requested.
	public Demo getDemo() {
		return new Demo();
	}   
}
