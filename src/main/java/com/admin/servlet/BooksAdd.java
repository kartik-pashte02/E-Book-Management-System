package com.admin.servlet;

import java.io.File;
import java.io.IOException;

import com.DAO.BookDAOImpl;
import com.DB.DBconnect;
import com.entity.BookDtls;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/add_books")
@MultipartConfig
public class BooksAdd extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		try {
			
			String bookName=req.getParameter("bname");
			String author=req.getParameter("author");
			String price=req.getParameter("price");
			String categories=req.getParameter("categories");
			String status=req.getParameter("status");
			Part part=req.getPart("bimg");
			String fileName=part.getSubmittedFileName();

     BookDtls b=new BookDtls(bookName,author,price,categories,status,fileName,"admin");
		System.out.println(b);
		
		 BookDAOImpl dao=new BookDAOImpl(DBconnect.getConn());
		 
		
		 
	boolean f=dao.addBooks(b);
		
		HttpSession session = req.getSession();
		
	 	if(f) 
		{
	 		String path = getServletContext().getRealPath("") + File.separator + "books";
	 		File file = new File(path);

	 		if (!file.exists()) {
	 		    file.mkdirs();
	 		}

	 		System.out.println("PATH = " + path);
	 		System.out.println("FILE = " + fileName);

	 		part.write(path + File.separator + fileName);
	 		
			session.setAttribute("succMsg", "Book Add Sucessfully");
			resp.sendRedirect("admin/add_books.jsp");
		}else 
		{
			session.setAttribute("failedMsg", "Something wrong on Server");
		resp.sendRedirect("admin/add_books.jsp");
   }
   
  
     
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
