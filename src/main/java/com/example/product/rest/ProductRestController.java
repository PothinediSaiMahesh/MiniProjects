package com.example.product.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product.entity.Product;
import com.example.product.exception.ProductNotFoundException;
import com.example.product.servie.IProductService;

@RestController
@RequestMapping("/product")
public class ProductRestController {

	@Autowired
	private IProductService service;
	
	//1)create product
	@PostMapping("/save")
	public ResponseEntity<String> createProduct(@RequestBody Product p){
		Integer id = service.saveProduct(p);
		String body = "Product"+id+"created";
		return new ResponseEntity<>(body,HttpStatus.CREATED);
		
	}
	//2)get All Products
	@GetMapping("/all")
	public ResponseEntity<List<Product>> getAllProducts(){
		List<Product> list = service.getAllProducts();
		return new ResponseEntity<List<Product>>(list,HttpStatus.OK);

		}
	//3)get product by id
	@GetMapping("/one/{id}")
	public ResponseEntity<?> getProductById(@PathVariable Integer id){
		
		ResponseEntity<?> response = null;
		try {
		
		
		Product product = service.getOneProduct(id);
		response = new ResponseEntity<Product>(product,HttpStatus.OK);
		}
		catch(ProductNotFoundException e) {
			e.printStackTrace();
			response = new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);			
		}
		
		
		return response;
		
	}
	//4. remove one by id
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<String> deleteProduct(
	@PathVariable Integer id)

	{

	ResponseEntity<String> response = null;
	try {

	service.delereProduct(id);
	response = new ResponseEntity<String>(
	id +" - Removed",

	HttpStatus.OK);

	} catch (ProductNotFoundException e) {

	e.printStackTrace();
	response = new ResponseEntity<String>(

	e.getMessage(),

	HttpStatus.INTERNAL_SERVER_ERROR);

	}

	return response;

	}
	//5. update product
	@PutMapping("/update")
	public ResponseEntity<String> updateProduct(@RequestBody Product product) {
	    ResponseEntity<String> response = null;
	    try {
	        service.updateProduct(product);
	        response = new ResponseEntity<String>(
	                "Product '" + product.getProdId() + "' updated successfully!",
	                HttpStatus.OK);
	    } catch (ProductNotFoundException e) {
	        e.printStackTrace();
	        response = new ResponseEntity<String>(
	                e.getMessage(),
	                HttpStatus.NOT_FOUND);
	    }
	    return response;
	}
}


