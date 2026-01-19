package JavaBeans;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import config.AppConfig;

public class CompasDriver {

	public static void main(String[] args) {
		
		//AnnotationConfigApplicationContext is used because your configuration is done using Java + annotations, not XML.
		//ClassPathXmlApplicationContext is used only when configuration is in XML.
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//		Compas compas = context.getBean(Compas.class);
//		System.out.println(compas.getRuler());
//		compas.getRuler().measure();
		
		Demo demo = context.getBean(Demo.class);
		System.out.println(context.getBean(Demo.class));
		System.out.println(context.getBean(Demo.class));
		
	}

}
