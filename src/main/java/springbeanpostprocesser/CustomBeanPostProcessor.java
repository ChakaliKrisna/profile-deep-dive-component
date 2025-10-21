package springbeanpostprocesser;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class CustomBeanPostProcessor implements BeanPostProcessor{

	@Override
	public @Nullable Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
		// TODO Auto-generated method stub
//		return BeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
		
		
		System.out.println("inside the postprocesser before initialization");
		
		return bean;
	}

	@Override
	public @Nullable Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
		// TODO Auto-generated method stub
		System.out.println("inside the postprocesser after  initialization");
		return bean;
	}
	

	
	
}
