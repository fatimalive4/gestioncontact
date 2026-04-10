package dao;
import java.sql.*;import java.util.*;import model.Contact;
public class ContactDao {
Connection conn;
public ContactDao(){
try{
Class.forName("com.mysql.cj.jdbc.Driver");
conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
}catch(Exception e){e.printStackTrace();}
}
public void addContact(Contact c)throws SQLException{
PreparedStatement ps=conn.prepareStatement("INSERT INTO contact(nom,email,tel) VALUES(?,?,?)");
ps.setString(1,c.getNom());ps.setString(2,c.getEmail());ps.setString(3,c.getTel());ps.executeUpdate();
}
public List<Contact> listContacts()throws SQLException{
List<Contact> l=new ArrayList<>();Statement st=conn.createStatement();ResultSet rs=st.executeQuery("SELECT * FROM contact");
while(rs.next()){Contact c=new Contact();c.setId(rs.getInt("id"));c.setNom(rs.getString("nom"));c.setEmail(rs.getString("email"));c.setTel(rs.getString("tel"));l.add(c);}return l;}
public void deleteContact(int id)throws SQLException{
PreparedStatement ps=conn.prepareStatement("DELETE FROM contact WHERE id=?");ps.setInt(1,id);ps.executeUpdate();}
}
