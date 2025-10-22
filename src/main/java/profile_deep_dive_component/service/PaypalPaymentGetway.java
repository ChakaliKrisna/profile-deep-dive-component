package profile_deep_dive_component.service;

public class PaypalPaymentGetway  implements PaymentGetway{
	
	@Override
	public void pay(int amount){
		System.out.println("paying through google pay");
		System.out.println("payment processing for amount "+ amount);
		
		
	}

}
