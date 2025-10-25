package com.example.product.servieimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product.entity.Product;
import com.example.product.exception.ProductNotFoundException;
import com.example.product.repo.ProductRepository;
import com.example.product.servie.IProductService;
import com.example.product.util.ProductUtil;
@Service
public class ProductServiceimpl implements IProductService {
	@Autowired
	private ProductRepository repo;
//	@Autowired
//	private ProductUtil util;
	

	@Override
	public Integer saveProduct(Product p) {
        ProductUtil.calculate(p);
		return repo.save(p).getProdId();
	}

	@Override
	public List<Product> getAllProducts() {

		return repo.findAll();
	}

	@Override
	public Product getOneProduct(Integer id) {
		/*
		Optional<Product> opt= repo.findById(id);
		if(opt.isPresent()){
			return opt.get();
		}
			else {
				throw new ProductNotFoundException(id+"-not exist");
			}
		  */
		return repo.findById(id).orElseThrow
				(()->new ProductNotFoundException(id+"not exist") );
	}

	@Override
	public void delereProduct(Integer id) {
		repo.deleteById(id);


	}

	@Override
	public void updateProduct(Product p) {
		if(p.getProdId()!=null &&

				repo.existsById(p.getProdId())) {

				ProductUtil.calculate(p);
				repo.save(p);

				} else {

				throw new

				ProductNotFoundException(p.getProdId()+ "- not exist");

				}

				}

}



