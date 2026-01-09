package com.id.microservice.order.controller;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.id.microservice.order.client.GatewayClient;
import com.id.microservice.order.dto.OrderRequest;
import com.id.microservice.order.dto.OrderRequest.UserDetails;
import com.id.microservice.order.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
@lombok.extern.log4j.Log4j2
public class OrderController {

	private final OrderService orderService;
	private final GatewayClient gatewayClient;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public String placeOrder(@RequestBody OrderRequest orderRequest,
			@RequestHeader("Authorization") String authorizationHeader) {
		// Retrieve user details using the authorization token
		Map<String, Object> userDetailsMap = gatewayClient.getUserDetails(authorizationHeader);
	    // Log the user details for debugging or audit purposes
	    log.info("User Details: {}", userDetailsMap);
		// Create the UserDetails object
		UserDetails userDetails = new UserDetails((String) userDetailsMap.get("email"),
				(String) userDetailsMap.get("given_name"), (String) userDetailsMap.get("family_name"));

		// Create a new OrderRequest with the UserDetails
		OrderRequest updatedOrderRequest = new OrderRequest(orderRequest.id(), orderRequest.orderNumber(),
				orderRequest.skuCode(), orderRequest.price(), orderRequest.quantity(), userDetails);

		// Place the order with the updated request
		orderService.placeOrder(updatedOrderRequest);

		return "Order Placed Successfully";
	}

	public CompletableFuture<String> fallbackMethod(OrderRequest orderRequest, RuntimeException runtimeException) {
		return CompletableFuture.supplyAsync(() -> "Oops! Something went wrong, please order after some time!");
	}

}
