package com.hb_Product_mgt.jan31;

import org.hibernate.Session;

public class ProductController {

	
	public void insertProduct() {
		Session senn=MyHb.getHbConf();
		System.out.println("Welcome");
		
		Product s=new Product(1,"Soap",14.00,5);
		senn.save(s);
		
		System.out.println("Product is ready to insert...");
		senn.beginTransaction().commit();
		System.out.println("Now Product Inserted successfulyyyyyy....");
		
		System.out.println("**********THANK YOU************");
	}

	public void getProduct()
	{
		Session senn=MyHb.getHbConf();
		Product p1=senn.get(Product.class, 1);
		System.out.println("Product Details....");
		System.out.println(p1);
		
	}
	public void updateProduct() {
		Session senn=MyHb.getHbConf();
		Product proGetDB=senn.get(Product.class, 1);
		String name="Pen";
		double price=20.00;
		int quantity=3;


		if(proGetDB!=null) {
			proGetDB.setName(name);
			proGetDB.setPrice(price);
			proGetDB.getQuantity();
			
		senn.update(proGetDB);
		senn.beginTransaction().commit();
		System.out.println("Update sucessfullyyyy....");
		}else {
			System.out.println("TERA ACCOUNT DELETE HO GAYA HAII..");
			Product pdt=new Product();
			pdt.setName(name);
			pdt.setPrice(price);
			pdt.setPrice(price);
			
			senn.save(pdt);
			senn.beginTransaction().commit();
			System.out.println("insert successfully....");
		}
	}
	public void deleteProduct() {
		Session senn=MyHb.getHbConf();
		Product pdt = senn.get(Product.class, 1);
		if(pdt!=null) {
			senn.delete(pdt);
			System.out.println("Product deleted successfully...");
			senn.beginTransaction().commit();
		}else {
			System.out.println("Product not found");
		}
	}
}
