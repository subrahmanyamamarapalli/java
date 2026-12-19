package com.OOPS;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestBETODBconnection {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.driver");

		Connection con = DriverManager.getConnection("jdbc.mysql://localhost:3306/batch78", "root", "root");

		Statement st = con.createStatement();

		String sql = "select * from employee";

		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getInt(2));
			System.out.println(rs.getInt(3));
			System.out.println(rs.getString(4));
			System.out.println(rs.getString(5));

		}

		rs.close();
		st.close();
		con.close();
	}

}
