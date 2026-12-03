package com.Intf3.kodewala;

interface Ecommerce{
	
	void doOrder();
	void selectItem();
	void doPayment();
	
	default void generteInvoice() {
		System.out.println("Generate invoice generically....");
	}
	
	static void printInvoicePdf(String path, String logo) {
		
		System.out.println("Connecting to the PDF Service::");
		System.out.println("Path : " + path);
		System.out.println("Company Logo : " + logo);
		System.out.println("Invoice PDF generated...");
		
	}
}

class Amazon1 implements Ecommerce {

	@Override
	public void doOrder() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void selectItem() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void doPayment() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void generteInvoice() {
		System.out.println("Generating amazon invoice");
	}
}

class Flipkart1 implements Ecommerce {

	@Override
	public void doOrder() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void selectItem() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void doPayment() {
		// TODO Auto-generated method stub
		
	}
	
}

public class PracticeDriver {
	
	public static void main(String[] args) {
		
		Ecommerce amazon = new Amazon1();
		amazon.generteInvoice();
		
		Ecommerce.printInvoicePdf("flipkart-invoice.pdf", "Flipkart Logo");
	}
}
