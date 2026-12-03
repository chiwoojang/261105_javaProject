package mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MySql01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connect c = new Connect();
		
		String sql= "select name,phone from test_table";
		
		try (Connection conn = c.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql);
			 ResultSet rs = pstmt.executeQuery();){
			
			System.out.println("SQL 연결 성공");
			
			
			while(rs.next()) {
				System.out.printf("%s | %s \n",rs.getString("name"),rs.getString("phone"));
			}
			if(!conn.isClosed()) {
				conn.close();
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();				
		}

	}

}

class Connect{
	private final String URL=
			"jdbc:mysql://localhost:3306/test?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";
	private final String USER = "mysqlUser";
	private final String PASSWORD = "mysql";
	
	public Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
	
	
}