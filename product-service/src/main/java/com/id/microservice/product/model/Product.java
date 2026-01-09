package com.id.microservice.product.model;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Builder;
import lombok.Data;

@Document(value = "product")
@Builder
@Data
public class Product {
	@Id
	private String id;
	private String name;
	private String description;
	private String skuCode;
	private BigDecimal price;
}
