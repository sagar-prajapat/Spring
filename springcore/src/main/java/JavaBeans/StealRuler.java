package JavaBeans;

import org.springframework.stereotype.Component;

@Component 
public class StealRuler implements Ruler{

	@Override
	public void measure() {
		System.out.println("Measuring by steal ruler");
		
	}

}
