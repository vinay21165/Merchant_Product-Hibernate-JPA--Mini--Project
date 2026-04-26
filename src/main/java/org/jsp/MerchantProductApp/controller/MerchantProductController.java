package org.jsp.MerchantProductApp.controller;

import java.util.List;
import java.util.Scanner;

import org.jsp.MerchantProductApp.Dao.MerchantDao;
import org.jsp.MerchantProductApp.Dao.ProductDao;
import org.jsp.MerchantProductApp.Dto.Merchant;
import org.jsp.MerchantProductApp.Dto.Product;

import antlr.collections.List;

public class MerchantProductController {
   static Scanner sc=new Scanner(System.in);
   static MerchantDao mdao =new MerchantDao();
   static ProductDao pdao = new ProductDao();
	public static void main(String[] args) 
	{
		System.out.println("1.Save Merchant");
		System.out.println("2.Update Merchant");
		System.out.println("3.Find Merchant By Id");
		System.out.println("4.Verify Merchant by email and password");
		System.out.println("5.Verify Merchant by phone and password");
		
		System.out.println("6.Add Product");
		System.out.println("7.Update Product");
		System.out.println("8.Find Products by Merchant id");
		System.out.println("9.Find Products by brand");
		System.out.println("10.Find Products by category");
		System.out.println("Enter your choice");
		
		int choice=sc.nextInt();
		switch (choice) {
		case 1:saveMerchant();
		break;
		
		case 2:updateMerchant();
		break;
		
		case 3:findMerchantById();
		break;
		
		case 4:VerifyMerchantByEmailAndPassword();
		break;
		
		case 5:VerifyMerchantByPhoneAndPassword();
		break;
		
		case 6:AddProduct();
		break;
		
		case 7:updateProduct();
		break;
		
		case 8:findProductsByMerchantId();
		break;
		
		case 9:findProductsByBrand();
		break;
		
		case 10:findProductsByCategory();
		break;
		
		default:
		    System.err.println("Invalid choice. Please select a valid option from the menu.");
		    break;
  }
}
	
	private static void findProductsByCategory() {

	    System.out.println("\n=== Search Products by Category ===");

	    System.out.print("Enter Category: ");
	    String category = sc.next(); // better than next()

	    List<Product> products = pdao.findProductByCategory(category);

	    if (!products.isEmpty()) {

	        System.out.println("\nProducts Found: " + products.size());

	        for (Product product : products) {
	            System.out.println("\n--- Product Details ---");
	            System.out.println("ID       : " + product.getId());
	            System.out.println("Name     : " + product.getName());
	            System.out.println("Brand    : " + product.getBrand());
	            System.out.println("Category : " + product.getCategory());
	            System.out.println("Cost     : " + product.getCost());
	        }

	    } else {
	        System.err.println("\nNo products found for the specified category.");
	    }
	}
	
	private static void findProductsByBrand() {

	    System.out.println("\n=== Search Products by Brand ===");

	    System.out.print("Enter Brand: ");
	    String brand = sc.next();

	    List<Product> list = pdao.findProductsByBrand(brand);

	    if (!list.isEmpty()) {

	        System.out.println("\nProducts Found: " + list.size());

	        for (Product p : list) {
	            System.out.println("\n--- Product Details ---");
	            System.out.println("ID       : " + p.getId());
	            System.out.println("Name     : " + p.getName());
	            System.out.println("Brand    : " + p.getBrand());
	            System.out.println("Category : " + p.getCategory());
	            System.out.println("Cost     : " + p.getCost());
	        }

	    } else {
	        System.err.println("\nNo products found for the given brand.");
	    }
	}
	
	private static void findProductsByMerchantId() {

	    System.out.println("\n=== View Products by Merchant ID ===");

	    System.out.print("Enter Merchant ID: ");
	    int id = sc.nextInt();
	    sc.nextLine();

	    List<Product> lpdb=pdao.findProductByMerchantId(id);
		if(lpdb.size()>0) {
			for (Product product : lpdb) {
				System.out.println(product);
			}
		}
		else {
			System.out.println("No prodcts are found since Merchant id is inavlid");
		}
	}
	
	private static void updateProduct() {

	    System.out.println("\n=== Update Product ===");

	    System.out.print("Enter Product ID: ");
	    int pid = sc.nextInt();
	    sc.nextLine(); // clear buffer

	    System.out.print("Enter Name: ");
	    String name = sc.nextLine();

	    System.out.print("Enter Brand: ");
	    String brand = sc.nextLine();

	    System.out.print("Enter Category: ");
	    String category = sc.nextLine();

	    System.out.print("Enter Cost: ");
	    double cost = sc.nextDouble();
	    sc.nextLine();

	    Product p = new Product();
	    p.setId(pid);
	    p.setName(name);
	    p.setBrand(brand);
	    p.setCategory(category);
	    p.setCost(cost);

	    Product updated = pdao.updateProduct(p);

	    if (updated != null) {
	        System.out.println("\nProduct updated successfully!");
	       
	    } else {
	        System.err.println("\nUpdate failed: Invalid Product ID.");
	    }
	}
	

	private static void AddProduct() {

	    System.out.println("=== Add Product ===");

	    System.out.print("Enter Merchant ID: ");
	    int merchantId = sc.nextInt();
	    sc.nextLine(); // clear buffer

	    System.out.println("Enter Product Details:");

	    System.out.print("Name: ");
	    String name = sc.nextLine();

	    System.out.print("Brand: ");
	    String brand = sc.nextLine();

	    System.out.print("Category: ");
	    String category = sc.nextLine();

	    System.out.print("Cost: ");
	    double cost = sc.nextDouble();
	    sc.nextLine(); //  clear buffer

	    Product product = new Product();
	    product.setName(name);
	    product.setBrand(brand);
	    product.setCategory(category);
	    product.setCost(cost);

	    Product savedProduct = pdao.addProduct(merchantId, product);

	    if (savedProduct != null) {
	        System.out.println("Product added successfully!");
	        System.out.println("Product ID : " + savedProduct.getId());
	        System.out.println("Name       : " + savedProduct.getName());
	        System.out.println("Brand      : " + savedProduct.getBrand());
	        System.out.println("Category   : " + savedProduct.getCategory());
	        System.out.println("Cost       : " + savedProduct.getCost());
	        System.out.println("--------------------------------");
	    } else {
	        System.err.println("Failed to add product: Invalid Merchant ID.");
	    }
	}

	private static void VerifyMerchantByPhoneAndPassword() {
		System.out.print("Enter phone:");
		Long phone =sc.nextLong();
		sc.nextLine();
		System.out.print("Enter password :");
		String password=sc.nextLine();
		Merchant merchant=mdao.VerifyMerchantByPhoneAndPassword(phone, password);
		if (merchant != null) {
		    System.out.println("\nLogin successful!");

		    System.out.println("\n=== Merchant Details ===");
		    System.out.println("ID           : " + merchant.getId());
		    System.out.println("Name         : " + merchant.getName());
		    System.out.println("Phone        : " + merchant.getPhone());
		    System.out.println("GST Number   : " + merchant.getGst_num());
		    System.out.println("Email        : " + merchant.getEmail());
		    System.out.println("--------------------------------");
		}
		else {
			System.out.println("Login failed: Invalid phone or password.");
		}
		
	}

	private static void VerifyMerchantByEmailAndPassword() {
		
		System.out.print("Enter email:");
		String email=sc.next();
		sc.nextLine();
		
		System.out.print("Enter password:");
		String password=sc.next();
		Merchant merchant=mdao.VerifyMerchantByEmailAndPassword(email, password);
		if (merchant != null) {
		    System.out.println("\nLogin successful!");

		    System.out.println("\n=== Merchant Details ===");
		    System.out.println("ID           : " + merchant.getId());
		    System.out.println("Name         : " + merchant.getName());
		    System.out.println("Phone        : " + merchant.getPhone());
		    System.out.println("GST Number   : " + merchant.getGst_num());
		    System.out.println("Email        : " + merchant.getEmail());
		    System.out.println("--------------------------------");
		}
		else {
			System.out.println("Login failed: Invalid Email or password.");
		}
		
	}

	private static void findMerchantById() {

	    System.out.println("=== Find Merchant By ID ===");

	    System.out.print("Enter Merchant ID: ");
	    int id = sc.nextInt(); // safer input handling

	    Merchant merchant = mdao.findMerchantById(id);

	    if (merchant != null) {
	        System.out.println("Merchant found successfully!");
	      
	    } else {
	        System.err.println("No merchant found with the provided ID.");
	    }
	}
	
	private static void updateMerchant() {

	    System.out.println("\n=== Update Merchant Details ===");

	    System.out.print("Enter Merchant ID: ");
	    int id = sc.nextInt();
	    sc.nextLine(); // clear buffer

	    System.out.print("Enter Name: ");
	    String name = sc.nextLine();

	    System.out.print("Enter Phone Number: ");
	    long phone = Long.parseLong(sc.nextLine());

	    System.out.print("Enter GST Number: ");
	    String gst = sc.nextLine();

	    System.out.print("Enter Email: ");
	    String email = sc.nextLine();

	    System.out.print("Enter Password: ");
	    String password = sc.nextLine();

	    Merchant m = new Merchant();
	    m.setId(id);
	    m.setName(name);
	    m.setPhone(phone);
	    m.setGst_num(gst);
	    m.setEmail(email);
	    m.setPassword(password);

	    Merchant updated = mdao.updateMerchant(m);

	    if (updated != null) {
	        System.out.println("\nMerchant updated successfully!");
	       
	    } else {
	        System.err.println("\nUpdate failed: No merchant found with the provided ID.");
	    }
	}
	
	private static void saveMerchant() {

	    System.out.println("=== Merchant Registration ===");

	    System.out.print("Enter Name: ");
	    String name = sc.next();

	    System.out.print("Enter Phone Number: ");
	    long phone = sc.nextLong();
	    sc.nextLine(); //  (clears buffer)

	    System.out.print("Enter GST Number: ");
	    String gst = sc.nextLine();

	    System.out.print("Enter Email: ");
	    String email = sc.nextLine();

	    System.out.print("Enter Password: ");
	    String password = sc.nextLine();

	    Merchant m = new Merchant();
	    m.setName(name);
	    m.setPhone(phone);
	    m.setGst_num(gst);
	    m.setEmail(email);
	    m.setPassword(password);

	    Merchant mdb = mdao.saveMerchant(m);

	    System.out.println("Merchant saved successfully with ID: " + mdb.getId());
	}
		
	
	
}	