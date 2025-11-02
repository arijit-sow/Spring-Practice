package jsp.springmvc;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class MyInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?>[] getRootConfigClasses() {
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		return new Class[]{MyConfig.class};//return configuration class
	}

	@Override
	protected String[] getServletMappings() {
		return new String[]{"/"}; //return common end point or base URL
	}

}
