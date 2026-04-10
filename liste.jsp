<%@ page import="java.util.*, model.Contact" %>
<h2>Liste des contacts</h2>
<a href="ajouter.jsp">Ajouter</a><br><br>
<table border="1">
<tr><th>ID</th><th>Nom</th><th>Email</th><th>Tel</th><th>Action</th></tr>
<%
List<Contact> contacts=(List<Contact>)request.getAttribute("contacts");
for(Contact c:contacts){
%>
<tr>
<td><%=c.getId()%></td>
<td><%=c.getNom()%></td>
<td><%=c.getEmail()%></td>
<td><%=c.getTel()%></td>
<td><a href="contact?action=delete&id=<%=c.getId()%>">Supprimer</a></td>
</tr>
<% } %>
</table>
