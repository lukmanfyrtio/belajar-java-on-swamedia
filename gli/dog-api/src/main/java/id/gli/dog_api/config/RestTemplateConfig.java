package id.gli.dog_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {
	private static final int SHORT_TIMEOUT = 2000;
	private static final int LONG_TIMEOUT = 5000;

	@Bean("shortTimeoutRestTemplate")
	protected RestTemplate shortTimeoutRestTemplate() {
		return new RestTemplate(clientHttpRequestFactory(SHORT_TIMEOUT));
	}

	@Bean("longTimeoutRestTemplate")
	protected RestTemplate longTimeoutRestTemplate() {
		return new RestTemplate(clientHttpRequestFactory(LONG_TIMEOUT));
	}

	private ClientHttpRequestFactory clientHttpRequestFactory(int timeout) {
		SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
		factory.setConnectTimeout(timeout);
		factory.setReadTimeout(timeout);
		return factory;
	}
}
