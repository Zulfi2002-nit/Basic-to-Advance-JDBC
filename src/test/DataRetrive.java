package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataRetrive {

	public static void main(String[] args) {
		String url ="jdbc:mysql://localhost:3306/mydatabase";
		String user = "root";
		String  password = "Zulfi@123";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url,user,password);
			
			if(con.isClosed()) System.out.println("connection is closed");
			else System.out.println("coonection created");
			
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery("Select * from customer67");
			System.out.println("---------customer details----------");
			while(rs.next()) {
				System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getLong(3)+"\t"+rs.getString(4)+" "+rs.getString(5));
				
			}
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
