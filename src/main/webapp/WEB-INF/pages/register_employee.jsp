<%@ page isELIgnored="false"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>

<h1 Style="color:blue,text-align:center"> Employee Registration!!</h1>

<frm:form modelAttribute="emp">

<table align="center" bgcolor="cyan">


<tr>
<td>Employee name::</td>
<td><frm:input path ="ename"/></td> 
</tr>
<tr>
<td>Employee Designation::</td>
<td><frm:input path ="job"/></td> 
</tr>
<tr>
<td>Employee Sal::</td>
<td><frm:input path ="sal"/></td> 
</tr>
<tr>
<td>Employee dept::</td>
<td><frm:input path ="deptno"/></td> 
</tr>
<tr>
<td colspan="2"><input type="submit" value="Register"></td>
<td colspan="2"><input type="reset" value="cancel"></td>
</tr>
</table>
</frm:form>
