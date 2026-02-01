package com.hb_Product_mgt.jan31;

import java.util.Scanner;

public class ProCRUDMainClient {
	public static void main(String[] args) {
		
	ProductController controller=new ProductController();
	Scanner sc=new Scanner(System.in);
	while(true) {
		System.out.println("1.Insert");
		System.out.println("2.Display");
		System.out.println("3.Update");
		System.out.println("4.Delete");
		System.out.println("5.Exit");
		System.out.println("Choose option");
		
		int choice=sc.nextInt();
		switch(choice) {
		
		case 1:
			controller.insertProduct();
			break;
		case 2:
			controller.getProduct();
			break;
		case 3:
			controller.updateProduct();
			break;
		case 4:
			controller.deleteProduct();
			break;
		case 5:
			System.exit(0);
		}
	}
}
}
