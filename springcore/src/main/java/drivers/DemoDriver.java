package drivers;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import classes.Demo;

public class DemoDriver {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		Demo demo = context.getBean(Demo.class);
		demo.m();
		System.out.println(demo);
	}

}
