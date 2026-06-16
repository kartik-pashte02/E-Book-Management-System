<%@page import="java.util.List"%>
<%@page import="com.entity.BookDtls"%>
<%@page import="com.DAO.BookDAOImpl"%>
<%@page import="com.DB.DBconnect"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EBook Home</title>

<%@include file="all_component/allcss.jsp"%>

<style>
.crd-ho:hover{
	background-color:#f7f7f7;
	cursor:pointer;
}
</style>

</head>
<body>

<%@include file="all_component/navbar.jsp"%>

<div class="container">

	<h3 class="text-center">Recent Books</h3>

	<div class="row">

	<%
	BookDAOImpl dao = new BookDAOImpl(DBconnect.getConn());
	List<BookDtls> list = dao.getAllBooks();

	for(BookDtls b : list){
	%>

		<div class="col-md-3">

			<div class="card crd-ho mt-3">

				<div class="card-body text-center">

					<img src="books/<%=b.getPhotoName()%>"
						style="width:150px;height:200px"
						class="img-thumbnail">

					<p><%=b.getBookName()%></p>

					<p><%=b.getAuthor()%></p>

					<p>Category : <%=b.getBookcategory()%></p>

					<div class="row justify-content-center">

						<a href="#" class="btn btn-danger btn-sm">
							Add Cart
						</a>

						<a href="#" class="btn btn-success btn-sm ml-1">
							View Details
						</a>

						<a href="#" class="btn btn-primary btn-sm ml-1">
							₹ <%=b.getPrice()%>
						</a>

					</div>

				</div>

			</div>

		</div>

	<%
	}
	%>

	</div>

</div>

</body>
</html>