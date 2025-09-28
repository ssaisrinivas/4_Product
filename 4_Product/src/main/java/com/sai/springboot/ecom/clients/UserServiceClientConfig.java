package com.sai.springboot.ecom.clients;

import java.util.Optional;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class UserServiceClientConfig {

	@Bean
	UserServiceClient restUserClientBuilderInterface(RestClient.Builder restClientBuilder) {

		RestClient restClient = restClientBuilder.baseUrl("http://USER-SERVICE")
				.defaultStatusHandler(HttpStatusCode::is4xxClientError, ((request, response) -> Optional.empty()))
				.build();
		RestClientAdapter adapter = RestClientAdapter.create(restClient);
		HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
		UserServiceClient service = factory.createClient(UserServiceClient.class);
		return service;
	}

}
