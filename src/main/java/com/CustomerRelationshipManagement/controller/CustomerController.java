package com.CustomerRelationshipManagement.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CustomerRelationshipManagement.entity.Customers;
import com.CustomerRelationshipManagement.service.CustomerService;


@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	
	CustomerService customerService;

	public CustomerController(CustomerService customerService) {
		super();
		this.customerService = customerService;
	}
	
	
	@PostMapping("/insert")
	public String insertCustomer(@RequestBody Customers customer) {
		
		String msg = customerService.insertCustomer(customer);
		
		return msg;
		
	}
	
	//data get from db
	
	@GetMapping
	public List<Customers> getCustomerList(){
		
		List<Customers> list = customerService.getCustomersList();
		return list;
	}
	
	@GetMapping("/{id}")
	public Customers getCustomerById(@PathVariable int id) {
		return customerService.getCustomerById(id);
		
	}
	
	
	@PutMapping
	public String customerUpdate(@RequestBody Customers customer) {
		return customerService.customerUpdate(customer);
		
	}
	
	
	@DeleteMapping("/{id}")
	public String customerDeleteById(@PathVariable int id) {
		return customerService.customerDeleteById(id);
		
	}
	
	@PostMapping
	public String insertMultipleCustomers(@RequestBody List<Customers> customers) {
		return customerService.insertMultipleCustomers(customers);
		
	}
	
	
	@GetMapping("/byname/{firstName}")
	public List<Customers> getCustomerByfirstName(@PathVariable String firstName){
		
		return customerService.getcustomerByFirstNaame(firstName);
		
	}
	 
	@GetMapping("/bylessthanage/{age}")
	public List<Customers> getCustomersByLessThanAge(@PathVariable int age){
		return customerService.getCustomerByLessThanAge(age);
		
	}
  	
	@GetMapping("/bygreaterthanage/{age}")
	public List<Customers> getCustomersByGreaterThanAge(@PathVariable int age){
		return customerService.getCustomerByGreaterThanAge(age);
		
	}
	
	@GetMapping("/byage/{age}")
	public List<Customers> getCustomerByAge(@PathVariable int age){
		return customerService.getCustomersByAge(age);
		
	}
	
	
	@GetMapping("/bylastname/{name}")
	public List<Customers>getCustomerByLastName(@PathVariable String name){
		return customerService.getCustomerByLastName(name);
		
	}
	
	@GetMapping("/byemail/{email}")
	public List<Customers>getCustomerByEmail(@PathVariable String email){
		return customerService.getCustomerByEmail(email);
		
	}
	
	@GetMapping("/bymobile/{mobNum}")
	public List<Customers>getCustomerByMobileNumber(@PathVariable String mobNum){
		return customerService.getCustomerByMobileNumber(mobNum);
		
	}
	
	
	@PutMapping("/fname/{id}")
	public String updateFirstName(@PathVariable int id, @RequestBody Map<String,String>request) {
		
		String firstName = request.get("firstName");
		return customerService.updateFirstName(id, firstName);
		
	}
	
	@PutMapping("/lname/{id}")
	public String updateLasttName(@PathVariable int id, @RequestBody Map<String,String>request) {
		
		String lastName = request.get("lastName");
		return customerService.updateLastName(id, lastName);
		
	}
	
	@PutMapping("/email/{id}")
	public String updateEmailId(@PathVariable int id, @RequestBody Map<String,String>request) {
		
		String emailId = request.get("EmailId");
		return customerService.updateEmail(id, emailId);
		
	}
	
	@PutMapping("/mobilenumber/{id}")
	public String updateMobileNumber(@PathVariable int id, @RequestBody Map<String,String>request) {
		
		String mobileNumber = request.get("MobileNumber");
		return customerService.updateMobileNumber(id, mobileNumber);
		
	}
	
	@PutMapping("/age/{id}")
	public String updateAge(@PathVariable int id, @RequestBody Map<String,Integer>request) {
		
		int age = request.get("Age");
		return customerService.updateAge(id, age);
		
	}
	
	@GetMapping("/firstnames")
	public List<String> getFirstNames(){
		return customerService.getCustomerFirstName();
		
		
		
	}
	
	@GetMapping("/lastnames")
	public List<String> getLastNames(){
		return customerService.getCustomerLastName();
		
		
		
	}
	
	

}
