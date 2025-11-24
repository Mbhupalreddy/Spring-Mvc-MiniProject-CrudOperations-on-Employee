<%@ page isELIgnored="false" import="java.util.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<c:choose>
<c:when test="${!empty empslist}">
<h1 style="color:red;text-align:center">Employees Report</h1>
<table border="1" align="center" bgcolor="cyan">
<tr style="color:red"><th>empno</th><th>ename</th><th>job</th><th>sal</th><th>deptno</th><th>operations</tr>
<c:forEach var="emp" items="${empslist}">
<tr style="color:blue">
<td>${emp.empno}</td>
<td>${emp.ename}</td>
<td>${emp.job}</td>
<td>${emp.sal}</td>
<td>${emp.deptno}</td>
<td><a href="emp_edit?no=${emp.empno}"><img alt="noimage" src="images/edit.jpeg" width="30px" height="30px"></a>
	<a href="emp_delete?no=${emp.empno}" onclick="return confirm('Do you want to delete the Employee!!')"><img alt="noimage" src="images/delete.jpeg" width="30px" height="30px"></a></td>
</tr>

</c:forEach>
</table>
</c:when>
<c:otherwise>
 <h2 style="color:red ;text-align:center">Employees not found!!</h2>
</c:otherwise>
</c:choose>
<br><br>
<center>
<h2 style="color:red;text-align=center">${resultmsg}</h2>
<a href="emp_add"><img alt="notFound" src="images/add.jpeg" width="80px" height="80px">Add Employee</a>&nbsp;&nbsp;&nbsp;
<a href="./"><img alt="notfound" src="images/home.jpeg" width="80px" height="80px">home</a>
</center>
