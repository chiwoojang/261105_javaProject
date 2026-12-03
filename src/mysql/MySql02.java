package mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Scanner;

public class MySql02 {

	private static final String URL="jdbc:mysql://localhost:3306/test?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";
	private static final String DB_USER="mysqlUser";
	private static final String DB_PASSWORD="mysql";
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String insertSql = "Insert into simple_board(id,title,content,w_date) values(?,?,?,?)";
		try(
				Scanner scan = new Scanner(System.in);
				Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
				PreparedStatement pstmt = conn.prepareStatement(insertSql);
				) {
			
			conn.setAutoCommit(false);
			for(int i=0; i<3;i++) {
				System.out.println("닉네임 입력 >");
				String id = scan.next();
				scan.nextLine();
				System.out.println("타이틀 입력 >");
				String title = scan.nextLine();
				System.out.println("내용 입력 >");
				String content = scan.nextLine();

				pstmt.setString(1, id);
				pstmt.setString(2, title);
				pstmt.setString(3, content);
				pstmt.setObject(4, LocalDateTime.now());;
				pstmt.addBatch();
				
			}
			int[] results = pstmt.executeBatch();
			conn.commit();
			
			System.out.println("쓰기 끝");
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

}

