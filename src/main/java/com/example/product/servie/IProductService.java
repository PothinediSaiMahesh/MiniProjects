package com.example.product.servie;

import java.util.List;

import com.example.product.entity.Product;

public interface IProductService {

	Integer saveProduct(Product p);
	List<Product> getAllProducts();
	Product getOneProduct(Integer id);
	void delereProduct(Integer id);
	void updateProduct(Product p);




}
