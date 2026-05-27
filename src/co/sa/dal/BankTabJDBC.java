package co.sa.dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BankTabJDBC {
	public List<Register> retRegs() {
		List<Register> regs = new ArrayList<Register>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/deltajavamay", "root", "admin");
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery("select * from register");
			while (rs.next()) {
				regs.add(new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return regs;
	}
}
