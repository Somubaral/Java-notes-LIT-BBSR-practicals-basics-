import java.sql.*;
public class first_connection {
    public static  void main(String[] args)throws Exception
    {
        Class.forName("oracle.jdbc.OracleDriver");
        Connection first=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
        if (first!=null) {
            System.out.println("Connected Successfully !");
            
        }
        else{
            System.out.println("Not yet Connected ! Try Again !");
        }
    Statement st=first.createStatement();
    st.executeUpdate("create Table Employee( Empid number(10) PRIMARY KEY,name varchar(15),salary float(10))");
    System.out.println("Table Created Successfully ... ");
    st.executeUpdate("insert into Employee values('100','Asutosh','1000000')");
    st.executeUpdate("insert into Employee values('101','Sasank','500000')");
    st.executeUpdate("insert into Employee values('103','Smruti','2000000')");
    System.out.println("Value inserted into table  ...");
    // System.out.println("==========Employee Table=========");
    // st.executeQuery("select * from Employee");
    // st.executeUpdate("drop table Employee");
    first.close();
    }
    }