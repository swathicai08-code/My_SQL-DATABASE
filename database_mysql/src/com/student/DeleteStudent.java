package com.student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class DeleteStudent {
public static void main(String[] args) {
	String sql="DELETE FROM students WHERE id =?";
	try(Connection con = DBConnection .getConnection();
			PreparedStatement ps=con.prepareStatement(sql)){
		ps.setInt(1, 2);
		int result = ps.executeUpdate();
		if(result>0) {
			System.out.println("Student deleted successfully");
		}
		else {
			System.out.println("student not deleted");
		}
	}catch(SQLException e) {
		e.printStackTrace();
	}
}
}
