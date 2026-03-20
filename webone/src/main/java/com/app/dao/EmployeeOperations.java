package com.app.dao;

import java.sql.Blob;
import java.util.List;

import javax.swing.JOptionPane;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.engine.jdbc.proxy.BlobProxy;
import org.hibernate.query.Query;

import com.app.entity.Account;
import com.app.entity.Employee;
import com.app.entity.VisualRecord;
import com.app.util.HibernateUtil;

public class EmployeeOperations {
	
	
	public int  insertEmployee(String name,double salary)
		{
			Transaction transaction=null;
			
			Employee emp=new Employee();
			
			emp.setName(name);
			emp.setSalary(salary);
			
			
			try(Session session=HibernateUtil.openFactory().openSession()) 
			{
				transaction=session.beginTransaction();
				
				session.persist(emp);
				
				
				transaction.commit();
				
				return 1;
				
			} catch (Exception e) {
				// TODO: handle exception
				
				if(transaction!=null)
					{
					
						transaction.rollback();
						return 0;
					}
			}
		
			
		
		
		
			return 0;
		
		}
	
	
	
	public List<Employee> showRecords()
		{
			List<Employee> list=null;
		
			try(Session session=HibernateUtil.openFactory().openSession())			
			{
				
				Query<Employee> query=session.createQuery("from Employee",Employee.class);
				
				list=query.getResultList();
				
				
			} catch (Exception e) {
				// TODO: handle exception
				
				JOptionPane.showMessageDialog(null, "Reason of Error::"+e.getMessage());
				
			}
		
		
		
		
		return list;
		
		
		}
	
	
	
	public int amountTransfer(int source,int target,double _amount)
		{
		
		
				int transactionStatus=0;
				Transaction transaction=null;
				Session session=HibernateUtil.openFactory().openSession();
				
				
				try
				{
					transaction=session.beginTransaction();
					
					Account source_ac=session.find(Account.class, source);
					
					Account target_ac=session.find(Account.class, target);
					
					
					source_ac.setBalance_amount(source_ac.getBalance_amount()- _amount);
					
					target_ac.setBalance_amount(target_ac.getBalance_amount()+ _amount);
					
					session.merge(source_ac);
					session.merge(target_ac);
					
					
					
					
					
					
					
					
					
					transaction.commit();
					transactionStatus=1;
					
					
					
				} catch (Exception e) {
					// TODO: handle exception
					
					if(transaction!=null && transaction.isActive())
						{
						
							transaction.rollback();
							transactionStatus=0;
							
						}
					
					
				}
				
				
				
				
				return transactionStatus;
			
		
		
		
		
		}
	
	
	public int  insertVisualRecord(String name,byte[] _image)
	{
		Transaction transaction=null;
		
		
	
	
		
		try(Session session=HibernateUtil.openFactory().openSession()) 
		{
			transaction=session.beginTransaction();
			
			
			Blob _image_in_blob=BlobProxy.generateProxy(_image);
			
			VisualRecord visualRecord=new VisualRecord();
			
			
			visualRecord.setName(name);
			visualRecord.setImage(_image_in_blob);
			session.persist(visualRecord);
			
			
			transaction.commit();
			
			return 1;
			
		} catch (Exception e) {
			// TODO: handle exception
			
			if(transaction!=null)
				{
				
					transaction.rollback();
					return 0;
				}
		}
	
		
	
	
	
		return 0;
	
	}
	
	

}
