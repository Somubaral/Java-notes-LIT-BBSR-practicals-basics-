import java.sql.*;
class Test 
{
    public static void main(String[] args) throws Exception
{

    Class.forName("oracle.jdbc.OracleDriver");
    Connection con = DriverManager.getConnection("java:oracle:thin:@localhost:1521:xe","system","system");

    if(con != null)
    {
        System.out.println("connected succesfully");
    }
    else
    {
        System.out.println("your connection has been failed");
    }
Statement st = con.createStatement();

st.executeUpdate("create table client_master(cname varchar2(10),cid number(10)) ");

System.out.println("table created succusfully");
st.executeUpdate("insert into client_master value('somu','100')");
st.executeUpdate("insert into client_master value('disha','101')");
st.executeUpdate("insert into client_master value('isha_chota_chora','420')");

System.out.println("record insert succesfully but one chora is their");

st.executeUpdate("drop table client_master");
System.out.println("isha is chota chora");

}
}