package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.modal.Customer;
import com.example.demo.repo.Custrepo;

@Service
public class Custservice {

	@Autowired
	private Custrepo custrepo;

	// Insert
	public Customer insert(Customer customer) {
		
		
		return custrepo.save(customer);
	}

	// Update
	public Customer update(Customer customer, int id) {
		Customer existing = custrepo.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));

		if (existing != null) {
			existing.setCname(customer.getCname());
			existing.setCaddress(customer.getCaddress());
			existing.setCemail(customer.getCemail());
			return custrepo.save(existing);
		}
		return null;
	}

	// Delete
	public String delete(int id) {
		if (custrepo.existsById(id)) {
			custrepo.deleteById(id);
			return "Customer Deleted";
		}
		return "Customer not found";
	}
	
	//Fetch Single Customer
	public Customer singlefetch(int id) {
		return custrepo.findById(id).orElseThrow(()->new RuntimeException("Customer not Exist"));
	}
	
	//Fetch All Customer
	public List<Customer> allfetch() {
		List<Customer> list = new ArrayList<>();
		custrepo.findAll().forEach(list::add);
		return list;
	}
}
