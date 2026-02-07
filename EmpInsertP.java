import java.sql.*;
import java.util.*;

public class EmpInsertP
{
	public static void main(String[] args) {
	    try {
		   String no, na , sal,sql;
		   Scanner s = new Scanner(System.in);
		   Class.forName("oracle.jdbc.OracleDriver");
		   Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","mca","mca");
		   System.out.println("connected.."+con);
		   Statement st = con.createStatement();
		   PreparedStatement pst = con.prepareStatement("insert into emp values(?,?,?)");
		   System.out.println("enter the no,name and salry");
		        no = s.nextLine();
			na = s.nextLine();
			sal = s.nextLine();
			pst.setInt(1,Integer.parseInt(no));
			pst.setString(2,na);
			pst.setFloat(3,Float.parseFloat(sal));
			pst.executeUpdate();
			ResultSet rs = st.executeQuery("select * from emp1");
			
			while(rs.next())
			 {
				System.out.println(rs.getString(1) + " " + rs.getString(2)+ " " + rs.getString(3));
			 }
                } catch(Exception e) {
			e.printStackTrace();
             }
       }
}