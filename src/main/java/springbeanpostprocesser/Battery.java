package springbeanpostprocesser;

import org.springframework.stereotype.Component;

@Component
public class Battery {
	
	
	public Battery() {
		System.out.println("batter obj is initialiiuizeg........");
	}
	
	
	public void charge() {
		System.out.println("Charging");
	}

}
