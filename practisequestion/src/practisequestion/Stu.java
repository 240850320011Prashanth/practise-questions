package practisequestion;
import java.util.*;
import java.sql.*;
public class Stu {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/prash","root","2010030037");
		Statement s=cn.createStatement();
		String a= "insert into students(id ,name ,marks )Values(1,'prashanth',10)";
		int r=s.executeUpdate(a);
		System.out.println(r+"inserted");
		cn.close();
		
	}

}
