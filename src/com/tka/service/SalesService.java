package com.tka.service;

import java.util.ArrayList;
import java.util.List;
import com.tka.SalesDao.SalesDao;
import com.tka.entity.sales;

public class SalesService {

	public List<sales> getAllProducts() {
		System.out.println("inside service");
		
		
		SalesDao salesdao=new SalesDao();
	
		List<sales>allproducts=salesdao.getAllProducts();
		return allproducts ;
	}

	public List<sales> getProducts(String str) {
		List<sales>allproducts=this.getAllProducts();


		List<sales>chotuList=new ArrayList<>();
		
		

		for(sales s:allproducts) {
			if(s.getCategory().equals(str));
			chotuList.add(s);
			
		
		}
	
	
		return 	chotuList;
}

}
