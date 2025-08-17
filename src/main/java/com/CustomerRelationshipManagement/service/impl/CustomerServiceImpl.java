package com.CustomerRelationshipManagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.CustomerRelationshipManagement.dao.CustomerDao;
import com.CustomerRelationshipManagement.entity.Customers;
import com.CustomerRelationshipManagement.service.CustomerService;
//import com.CustomerRelationshipManagement.service.Loist;

@Service
public class CustomerServiceImpl implements CustomerService{

	CustomerDao customerDao;
	
	
	public CustomerServiceImpl(CustomerDao customerDao) {
		super();
		this.customerDao = customerDao;
	}


	@Override
	public String insertCustomer(Customers customer) {

		return customerDao.insertCustomer(customer);
	}


	@Override
	public List<Customers> getCustomersList() {

		List<Customers> list = customerDao.getCustomerList();

		return list;
	}


	@Override
	public Customers getCustomerById(int id) {

		Customers customer = customerDao.getcustomerById(id);

		return customer;
	}


	@Override
	public String customerUpdate(Customers customer) {


		return customerDao.updateCustomer(customer);
	}

 
	@Override
	public String customerDeleteById(int id) {
		
		return customerDao.deleteCustomerById(id);
	}


	@Override
	public String insertMultipleCustomers(List<Customers> customers) {

		return customerDao.insertMultipleCustomers(customers);
	}


	@Override
	public List<Customers> getcustomerByFirstNaame(String firstName) {

		return customerDao.getCustomersByFirstName(firstName);
	}


	@Override
	public List<Customers> getCustomerByLessThanAge(int age) {

		return customerDao.getCustomersByLessThanAge(age);
	}


	@Override
	public List<Customers> getCustomerByGreaterThanAge(int age) {


		return customerDao.getCustomersByGreaterThanAge(age);
	}


	@Override
	public List<Customers> getCustomersByAge(int age) {

		return customerDao.getCustommersByAge(age);
	}

	

	@Override
	public List<Customers> getCustomerByLastName(String name) {

		return customerDao.getCustomerByLastName(name);
	}


	@Override
	public List<Customers> getCustomerByEmail(String email) {

		return customerDao.getCustomerByEmail(email);
	}


	@Override
	public List<Customers> getCustomerByMobileNumber(String mobileNumber) {


		return customerDao.getCustomerByMobileNumber(mobileNumber);
	}


	@Override
	public String updateFirstName(int id, String firstName) {

		return customerDao.updateFirstName(id, firstName);
	}


	@Override
	public String updateLastName(int id, String lastName) {

		return customerDao.updateLastName(id, lastName);
	}


	@Override
	public String updateEmail(int id, String emailId) {

		return customerDao.updateEmailId(id, emailId);
	}


	@Override
	public String updateMobileNumber(int id, String mobileNumber) {
		
		return customerDao.updateMobileNumer(id, mobileNumber);
	}


	@Override
	public String updateAge(int id, int age) {

		return customerDao.updateAge(id, age);
	}


	@Override
	public List<String> getCustomerFirstName() {
		
		return customerDao.getCustomersFirstNames();
	}


	@Override
	public List<String> getCustomerLastName() {

		return customerDao.getCustomersLastNames();
	}

}
