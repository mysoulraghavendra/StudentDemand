package com.app;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Blob;

import com.app.dao.EmployeeOperations;
import com.app.entity.VisualRecord;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@MultipartConfig(maxFileSize = 10000000L)
@WebServlet("/InsertionServlet")
public class InsertionServlet extends HttpServlet{
	
	EmployeeOperations emp;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		super.init(config);
		
		emp=new EmployeeOperations();
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out=resp.getWriter();
		
		try {
			
			String name=req.getParameter("txt_name");
			Part _image_in_part=req.getPart("file_upload");
			InputStream ins=_image_in_part.getInputStream();
			
			byte[] _image_in_bits=ins.readAllBytes();
			
			
		
			
			
			int status=emp.insertVisualRecord(name, _image_in_bits);
			
			if(status>0)
				{
				
					out.print("Record Inserted");
				}
			
			
		} catch (Exception e) {
			// TODO: handle exception
			out.println("Reason of Error::"+e.getMessage());
			
		}
		
		out.close();
		
		
	}

}
