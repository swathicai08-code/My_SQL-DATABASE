package com.student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class UpdateStudentData {
public static void main(String[] args) {
	String sql = "UPDATE students SET Course=? WHERE id = ?";
	try( Connection con = DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(sql)){
		ps.setString(1, "SpringBoot");
		ps.setInt(2,1);
		int result=ps.executeUpdate();
		if(result>0) {
			System.out.println("Student updted succesfully");
		}else {
			System.out.println("student not updated");
		}
	}catch(SQLException e) {
		e.printStackTrace();
	}
}
}
