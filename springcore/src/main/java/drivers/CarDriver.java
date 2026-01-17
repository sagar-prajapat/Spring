package drivers;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import JavaBeans.Car;
import config.AppConfig;

public class CarDriver {

	public static void main(String[] args) {
		ApplicationContext context = new  AnnotationConfigApplicationContext(AppConfig.class);
		Car car = context.getBean(Car.class);
		car.run();
		
		System.out.println("Model: "+car.getModel());
		System.out.println("Brand: "+car.getBrand());
		System.out.println("Tyre: "+car.getTyres());
		System.out.println("Price: "+car.getPriceRange());
		System.out.println("Engine CC: "+car.getEngine().getCc());
		System.out.println("Engine Type: "+car.getEngine().getType());

	}

}
