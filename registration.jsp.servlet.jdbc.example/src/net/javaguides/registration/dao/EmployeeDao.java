package net.javaguides.registration.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import net.javaguides.registration.model.Employee;
public class EmployeeDao {

	public int registerEmployee(Employee employee)throws ClassNotFoundException{ 
		String INSERT_USERS_SQL = "INSERT INTO employee" +
	     " (id, first_name, last_name, username, password, address, contact) VALUES" +
		 " (?, ?, ?, ?, ?, ?, ?)";
		
		int result = 0;
		
		Class.forName("com.mysql.jdbc.Driver");
		
		try (Connection connection = DriverManager
			.getConnection("jdbc:mysql://localhost:3306/mysql_database","root","zipporazariah");
				
				PreparedStatement preparedStatment = connection.prepareStatement(INSERT_USERS_SQL)){
			
			preparedStatment.setInt(1,1);
			preparedStatment.setString(2,employee.getFirstName());
			preparedStatment.setString(3,employee.getLastName());
			preparedStatment.setString(4,employee.getUsername());
			preparedStatment.setString(5,employee.getPassword());
			preparedStatment.setString(6,employee.getAddress());
			preparedStatment.setString(7,employee.getContact());

			System.out.println(preparedStatment);
			
			result = preparedStatment.executeUpdate();
		}catch (SQLException e){
			e.printStackTrace();
		}
		return result;
}
}