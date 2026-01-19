package JavaBeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Component
@Setter
@Getter
public class Compas {
	
	@Autowired 
	@Qualifier("plasticRuler")
	//@Qualifier tells Spring exactly which bean to inject when more than one bean of the same type exists.
	private Ruler ruler;
}
