package JavaBeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component 
//@Primary is a Spring annotation used when multiple beans of the same type exist and Spring gets confused about which one to inject.
//@Primary
public class PlasticRuler implements Ruler{

	@Override
	public void measure() {
		System.out.println("measuring by plastic ruler");
		
	}

}
