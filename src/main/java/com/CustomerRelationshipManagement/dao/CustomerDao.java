package com.CustomerRelationshipManagement.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.CustomerRelationshipManagement.entity.Customers;

@Repository
public class CustomerDao {

	SessionFactory sf;

	public CustomerDao(SessionFactory sf) {
		super();
		this.sf = sf;
	}
	
	
	// single customer insert
	
	public String insertCustomer(Customers customer) {
		
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		// insert, update, delete -> you need to use Transaction
		// save method -> session
		
		session.save(customer);
		tr.commit();
		session.close();
		
		return "Customer insert Successfully";
	}
	
	//get all data
	
	public List<Customers> getCustomerList() {
		Session session = sf.openSession();
		return session.createQuery("from Customers").list();

	}
	
	// single data get from db
	 
	public Customers getcustomerById(int id) {
		
		// get --> it will return null if object not found in db
		// load --> it will return objectNotfoundException if object not found in db 
		
		Session session = sf.openSession();
		Customers customer = session.get(Customers.class, id);
		return customer;
		
	}
	
	// update data
	
	public String updateCustomer(Customers customer) {
		
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		
		session.update(customer);
		tr.commit();
		session.close();
		
		return "customer update successfully";
		
	}
	
	// data delete by id
	
	public String deleteCustomerById(int id) {
		
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		
		Customers customer = session.get(Customers.class, id);
		
		session.delete(customer);
		tr.commit();
		session.close();
		return "customer delete successfullyy";
		
		
	}
	
	// multiple customer insert
	
	public String insertMultipleCustomers(List<Customers> customers) {
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		for(Customers customer:customers) {
			session.save(customer);
		}
		tr.commit();
		session.close();
		return "customers are inserted successfully";
		
	}
	
	// data get by first name

	public List<Customers> getCustomersByFirstName(String firstName){
		
		Session session = sf.openSession();
		
		Query<Customers> customers = session.createQuery("from Customers c where c.firstName=:firstName",Customers.class);
		customers.setParameter("firstName", firstName);
		List<Customers> list = customers.list();
		
		return list;
		
		
	}
	
	// customer less than age
	
	public List<Customers> getCustomersByLessThanAge(int age){
		
		Session session = sf.openSession();
		Query<Customers> customers = session.createQuery("from Customers c where c.age<:age",Customers.class);
		customers.setParameter("age", age);
		List<Customers> list = customers.list();
		return list;
		
	}
	
	// customer greater than age
	
		public List<Customers> getCustomersByGreaterThanAge(int age){
			
			Session session = sf.openSession();
			Query<Customers> customers = session.createQuery("from Customers c where c.age>:age",Customers.class);
			customers.setParameter("age", age);
			List<Customers> list = customers.list();
			return list;
			
		}
		
		// data fetch by age
		
		public List<Customers> getCustommersByAge(int age){
			String hql = "from Customers c where c.age=:age";
			Session session = sf.openSession();
			Query<Customers> customers = session.createQuery(hql,Customers.class);
			customers.setParameter("age", age);
			List<Customers> list = customers.list();
			return list;
			
		}
		
		// data fetch by last name
		
		public List<Customers> getCustomerByLastName(String lastName){
			
			Session session = sf.openSession();
			Query<Customers> customers = session.createQuery("from Customers c where c.lastName=:lastName",Customers.class);
			
			customers.setParameter("lastName", lastName);
			List<Customers> list = customers.list();
		
			return list;
			
		}
		
		// data fetch by email
		
		           public List<Customers> getCustomerByEmail(String email){
					
					Session session = sf.openSession();
					Query<Customers> customers = session.createQuery("from Customers c where c.email=:email",Customers.class);
					
					customers.setParameter("email", email);
					List<Customers> list = customers.list();
				
					return list;
					
		}
		        // data fetch by mobile number
		   		
		   		public List<Customers> getCustomerByMobileNumber(String mobileNumber){
		   			
		   			Session session = sf.openSession();
		   			Query<Customers> customers = session.createQuery("from Customers c where c.mobileNumber=:mobileNumber",Customers.class);
		   			
		   			customers.setParameter("mobileNumber", mobileNumber);
		   			List<Customers> list = customers.list();
		   		
		   			return list;
		   			
		   		}
		   		
		   		// update first name
		   		
		   		public String updateFirstName(int id,String firstName) {
		   			
		   			Session session = sf.openSession();
		   			Transaction tr = session.beginTransaction();
		   			Customers customer = session.get(Customers.class, id);
		   			customer.setFirstName(firstName);
		   			tr.commit();
		   			session.close();
					return "updated successfully";
		   			
		   		}
		   		
               // update last name
		   		
		   		public String updateLastName(int id,String lastName) {
		   			
		   			Session session = sf.openSession();
		   			Transaction tr = session.beginTransaction();
		   			Customers customer = session.get(Customers.class, id);
		   			customer.setFirstName(lastName);
		   			tr.commit();
		   			session.close();
		   			
					return "lastName updated successfully";
		   			
		   		}
		   		
               // update Email id
		   		
		   		public String updateEmailId(int id,String emailId) {
		   			
		   			Session session = sf.openSession();
		   			Transaction tr = session.beginTransaction();
		   			Customers customer = session.get(Customers.class, id);
		   			customer.setEmail(emailId);
		   			tr.commit();
		   			session.close();
		   			
					return "Email has been updated successfully";
		   			
		   		}
		   		
                // update mobile Number
		   		
		   		public String updateMobileNumer(int id,String mobileNumber) {
		   			
		   			Session session = sf.openSession();
		   			Transaction tr = session.beginTransaction();
		   			Customers customer = session.get(Customers.class, id);
		   			customer.setMobileNumber(mobileNumber);
		   			tr.commit();
		   			session.close();
		   			
					return "Mobile Number has been updated successfully";
		   			
		   		}
		   		
                  // update age
		   		
		   		public String updateAge(int id,int age) {
		   			
		   			Session session = sf.openSession();
		   			Transaction tr = session.beginTransaction();
		   			Customers customer = session.get(Customers.class, id);
		   			customer.setAge(age);
		   			tr.commit();
		   			session.close();
		   			
					return "Age has been updated successfully";
		   			
		   		}
		   		
		   		// get first name
		   		
		   		public List<String> getCustomersFirstNames(){
		   			Session session = sf.openSession();
					return session.createQuery("select c.firstName from Customers c").list();
		   			
		   		}
		   		
               // get last name
		   		
		   		public List<String> getCustomersLastNames(){
		   			Session session = sf.openSession();
					return session.createQuery("select c.lastName from Customers c").list();
		   			
		   		}

	
}

