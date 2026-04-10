package web;
import dao.ContactDao;import model.Contact;
import javax.servlet.*;import javax.servlet.annotation.WebServlet;import javax.servlet.http.*;import java.io.IOException;
@WebServlet("/contact")
public class ContactServlet extends HttpServlet{
ContactDao dao=new ContactDao();
protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
String action=req.getParameter("action");
try{
if(action==null||action.equals("list")){
req.setAttribute("contacts",dao.listContacts());
req.getRequestDispatcher("liste.jsp").forward(req,resp);
}else if(action.equals("delete")){
int id=Integer.parseInt(req.getParameter("id"));
dao.deleteContact(id);resp.sendRedirect("contact?action=list");
}}catch(Exception e){e.printStackTrace();}}
protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
String nom=req.getParameter("nom");String email=req.getParameter("email");String tel=req.getParameter("tel");
try{dao.addContact(new Contact(nom,email,tel));resp.sendRedirect("contact?action=list");}catch(Exception e){e.printStackTrace();}}
}
