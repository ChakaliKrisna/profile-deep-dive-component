package springbeanpostprocesser;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

//@Component
public class Laptop implements InitializingBean{
	
	@Autowired
	private Battery battery;
	
	
	public Laptop(){
		System.out.println("laptop is initialiiuizeg........");
	
	}
	@PostConstruct
	public void runAtStart() {
		System.out.println("run at Start for laptop method......");
		
	}
	

	public void init() {
		System.out.println("init method for laptop");
		
	}
	
	
	public void setBattery(Battery battery){
		this.battery = battery;
	}

	public void ChargingLaptop(){
		battery.charge();
		
	}
	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("after property set for laptop");
		
	}

}
