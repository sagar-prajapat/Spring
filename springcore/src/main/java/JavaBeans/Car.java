package JavaBeans;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;


 
@Component("my_car")
@Getter
@Setter
@PropertySource("classpath:car.properties") 
public class Car {
	
	@Value("${car.model}")
	private String model;
	
	@Value("${car.brand}")
	private String brand;
	
	@Value("${car.tyres}")
	private List<String> tyres;
	
	@Value("#{${car.priceRange}}")
	private Map<String,String> priceRange;
	
//	field injection
	@Autowired
	private Engine engine;
	
//@Setter(AccessLevel.NONE) is a Lombok annotation used to stop Lombok from generating a setter method
//for a field (or an entire class).
//	@Setter(AccessLevel.NONE)
//	private Engine engine;
	
	
//	setter injection
//	we must call this setter to do dependency injection using setter
//	public void setEngine(Engine engine) {
//		this.engine = engine;
//	}
	
	
//  constructor injection	
//	Car(Engine engine){
//		this.engine=engine;
//	}

	
	public void run() {
		System.out.println("Car is running");
	}
	
	
}
