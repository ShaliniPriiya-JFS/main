package new_package;
import java.util.Scanner;

public class ShoppingCart {
	static String storeName="VIJETHA";
	String productName;
	String customerName;
	double price;
	int quantity;
	int product;
	int discount;

	
	void addProduct(String productName1,double price1,int quantity1) {
		productName=productName1;
		price =price1;
		quantity = quantity1;
		
		System.out.println("_____________product added successfully_____________");	
	}
		
	void calTotal(double discount) {
		
		double totalAmount =quantity*price;	
		System.out.println("the total amount is :"+totalAmount);
		discount = price*50/100;
		System.out.println("the discount is      :"+discount);
		
	}
	void displayCart() {
		System.out.println("store name               :"+storeName);
		System.out.println("product name is          :"+productName);
		System.out.println("price is                 :"+price);
		System.out.println("quantity                 :"+quantity);
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter customer name:");
        String customerName1 = sc.nextLine();

        System.out.println("Enter product name:");
        String productName1 = sc.nextLine();

        System.out.println("Enter price:");
        double price1 = sc.nextDouble();

        System.out.println("Enter quantity:");
        int quantity1 = sc.nextInt();

        ShoppingCart sc1 = new ShoppingCart();

        sc1.customerName = customerName1;

        sc1.addProduct(productName1, price1, quantity1);

        sc1.calTotal(10);

        sc1.displayCart();
		
		 sc.nextLine(); // consume leftover Enter

	        System.out.println("\nEnter customer name:");
	        String customerName2 = sc.nextLine();

	        System.out.println("Enter product name:");
	        String productName2 = sc.nextLine();

	        System.out.println("Enter price:");
	        double price2 = sc.nextDouble();

	        System.out.println("Enter quantity:");
	        int quantity2 = sc.nextInt();

	        ShoppingCart sc2 = new ShoppingCart();

	        sc2.customerName = customerName2;

	        sc2.addProduct(productName2, price2, quantity2);

	        sc2.calTotal(10);

	        sc2.displayCart();

	        sc.close();
		
		
	}

}
