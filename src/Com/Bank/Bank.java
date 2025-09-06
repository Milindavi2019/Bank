package Com.Bank;

import java.util.Scanner;

public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);		// TODO Auto-generated method stub
		System.out.println("*Enter Customer Name :");
		String customername=scanner.nextLine();
		System.out.println("*Enter Customer ID :");
		String customerID=scanner.nextLine();
		System.out.println("*Enter Customer Address :");
		String customeraddress=scanner.nextLine();
		System.out.println("*Enter Customer Mobile Number :");
		String mobileno=scanner.nextLine();
		System.out.println("*Enter Customer Account Number :");
		String customeraccountno=scanner.nextLine();
		System.out.println("*Enter Customer Name :"+customername);
		System.out.println("*Enter Customer ID :"+customerID);
		System.out.println("*Enter Customer Address :"+customeraddress);
		System.out.println("*Enter Customer Mobile Number :"+mobileno);
		System.out.println("*Enter Customer Account Number :"+customerID);
		System.out.println("*Enter Customer Account Number :"+customeraccountno);
		         scanner.close();

	}

}
