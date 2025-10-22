package profile_deep_dive_component.service;

public class GpayPaymentGetway  implements PaymentGetway{
	
	@Override
	public void pay(int amount){
		System.out.println("paying through paypal");
		System.out.println("payment processing for amount "+ amount);
		
		
	}

}
