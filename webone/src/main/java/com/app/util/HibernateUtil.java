package com.app.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {
	
	private static SessionFactory sessionFactory=getSessionFactory();

	private static SessionFactory getSessionFactory() {
		// TODO Auto-generated method stub
		
		try {
			
			
				if(sessionFactory==null)
					{
					
						sessionFactory=new MetadataSources(new StandardServiceRegistryBuilder().configure().build()).getMetadataBuilder().build().getSessionFactoryBuilder().build();
						
						/*
						
						StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure().build(); 
						
						MetadataSources sources=new MetadataSources(ssr);
						
						Metadata metadata=sources.getMetadataBuilder().build();
						
						sessionFactory=metadata.getSessionFactoryBuilder().build();
						*/
						
					
					}
			
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
			
			
			throw new ExceptionInInitializerError(e);
		}
		return sessionFactory;
	}
	
	
	public static SessionFactory openFactory()
		{
		
		
			return getSessionFactory();
		}
	
	public static void shutDown()
		{
		
			getSessionFactory().close();
		}
	

}
