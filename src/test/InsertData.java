package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertData {

	
	
	public static void main(String[] args) {
		
			
		Scanner sc = new Scanner(System.in);
		try (sc;){
		System.out.print("Enter the Book Id : ");
		int b_Id = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter the Book Name : ");
		String b_Name =  sc.nextLine();
		
		System.out.print("Enter the Book Price : ");
		int b_Price = sc.nextInt(); 
		sc.nextLine();
		
		System.out.print("Enter the Book Author Name : ");
		String b_Author = sc.nextLine();
		
		
		 String url ="jdbc:mysql://localhost:3306/mydatabase";
		 String user = "root";
		 String  password = "Zulfi@123";
		
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url,user,password);
			
			Statement stm = con.createStatement();
			int k = stm.executeUpdate
					("insert into Bookstore66 values ("+b_Id+",'"+b_Name+"',"+b_Price+",'"+b_Author+"') ");
			System.out.println("the value in k : "+k);
			
			if(k>0) System.out.println("Book Details inserted Successfully..");
			
			con.close();
		}
			catch(SQLIntegrityConstraintViolationException sicve) {
				System.out.println("Book Details Already Available");
			}
		catch(Exception e) {
			e.printStackTrace();
		}
		

	}

}
