package com.CustomerRelationshipManagement.service;

import java.util.List;

import com.CustomerRelationshipManagement.entity.Customers;

public interface CustomerService {

	String insertCustomer(Customers customer);
	
	List<Customers> getCustomersList();
	
	Customers getCustomerById(int id);
	
	String customerUpdate(Customers customer);
	
	String customerDeleteById(int id);
	
	String insertMultipleCustomers(List<Customers> customers);
	
	List<Customers> getcustomerByFirstNaame(String firstName);
	
	List<Customers> getCustomerByLessThanAge(int age);
	
	List<Customers> getCustomerByGreaterThanAge(int age);
	
	List<Customers> getCustomersByAge(int age);
	
	List<Customers> getCustomerByLastName(String name);
	
	List<Customers> getCustomerByEmail(String email);
	
	List<Customers> getCustomerByMobileNumber(String mobNum);
	
	String updateFirstName(int id,String firstName);
	
	String updateLastName(int id,String lastName);
	
	String updateEmail(int id, String emailId);
	
	String updateMobileNumber(int id, String mobileNumber);
	
	String updateAge(int id, int age);
	
	List<String> getCustomerFirstName();
	
	List<String> getCustomerLastName();
}
