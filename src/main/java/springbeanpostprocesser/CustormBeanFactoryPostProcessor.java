package springbeanpostprocesser;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.stereotype.Component;



public class CustormBeanFactoryPostProcessor  implements BeanFactoryPostProcessor {

	@Override
	public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
//		// TODO Auto-generated method stub
//		System.out.println("custom bean factory postprocessor122");
//		String[] beandefNamesArray=beanFactory.getBeanDefinitionNames();
//		for(String beanName:beandefNamesArray) {
//			BeanDefinition beandef=beanFactory.getBeanDefinition(beanName);
//			 String className = beandef.getBeanClassName(); // may be null!
//
//
//		if(className != null && className.toLowerCase().endsWith("laptop")) {
//			System.out.println("////////LAP TOP BEAN IS ALTERING//////");
//			beandef.setScope(BeanDefinition.SCOPE_PROTOTYPE);
//			beandef.setInitMethodName("init");
//			System.out.println(beandef);
//			
//			System.out.println("/////////");
//			
//		}
//			
//		}
//		BeanDefinition lap=beanFactory.getBeanDefinition("laptop");
//		System.out.println("******************");
//		System.out.println(lap);
//		System.out.println("******************");
	}

}
