package com.example.product.exception;

public class ProductNotFoundException extends RuntimeException {
	
	public static final long serialVersionUID=1L;
	
	public ProductNotFoundException() {
		super();
		
	}

	public ProductNotFoundException(String message) {
		super(message);
		
	}
}
