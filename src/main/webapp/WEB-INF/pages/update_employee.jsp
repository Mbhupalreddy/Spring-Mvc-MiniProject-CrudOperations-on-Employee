<%@ page isELIgnored="false"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>

<h1 Style="color:blue,text-align:center">  Update Employee !!</h1>

<frm:form modelAttribute="emp">

<table align="center" bgcolor="cyan">
<tr>
<td>Employee Number::</td>
<td><frm:input path ="empno" readonly="true"/></td> 
</tr>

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
<td colspan="2"><input type="submit" value="update Employee"></td>
<td colspan="2"><input type="reset" value="cancel"></td>
</tr>
</table>
</frm:form>
