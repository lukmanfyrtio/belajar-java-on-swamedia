package com.id.microservice.order.client;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.service.annotation.GetExchange;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@groovy.util.logging.Slf4j
public interface GatewayClient {

	Logger log = LoggerFactory.getLogger(GatewayClient.class);

	@GetExchange("/api/users")
	@CircuitBreaker(name = "gateway", fallbackMethod = "fallbackMethod")
	@Retry(name = "gateway")
	Map<String, Object> getUserDetails(@RequestHeader("Authorization") String authorizationHeader);

	default boolean fallbackMethod(String code, Integer quantity, Throwable throwable) {
		log.info("Cannot get inventory for skucode {}, failure reason: {}", code, throwable.getMessage());
		return false;
	}
}
