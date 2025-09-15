package com.tka.controller;

import java.util.List;

import com.tka.entity.sales;
import com.tka.service.SalesService;

public class SalesController {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
  System.out.println("Inside controller");
  SalesService salesservice=new SalesService();
  
  
  
//  display all product
//	List<sales> ele_product =salesservice.getAllProducts("electronics");
//	System.out.println(ele_product);
  
  
  List<sales>ele_product=salesservice.getProducts("electroini");
  System.out.println(ele_product);
	}

}
