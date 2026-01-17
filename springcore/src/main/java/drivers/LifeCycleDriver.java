package drivers;


import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import classes.BeanLifeCycle;

public class LifeCycleDriver {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		BeanLifeCycle bl= context.getBean(BeanLifeCycle.class);
		bl.test();
		context.close();
		System.out.println("Destroyed");
		

	}

}
