package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.modal.Customer;
import com.example.demo.service.Custservice;

//{
//    "cname":"Yuvraj",
//    "caddress": "Ranip",
//    "cemail": "yuv123@gmail.com",
//    "products": [
//        {
//            "pname": "Play Station 6",
//            "pprice": "₹70,000"
//        }
//    ]
//}

@RestController
public class Ccontroller {

	@Autowired
	private Custservice custservice;
	
	@PostMapping("/customer")
	public Customer insert(@RequestBody Customer customer) {
		return custservice.insert(customer);
	}
	
	@PutMapping("/customer/{id}")
	public Customer update(@RequestBody Customer customer,@PathVariable int id) {
		return custservice.update(customer, id);
	}
	
	@DeleteMapping("/customer/{id}")
	public void delete(@PathVariable int id) {
		custservice.delete(id);
	}
	
	@GetMapping("/customer/{id}")
	public Customer singlefetch(@PathVariable int id) {
		return custservice.singlefetch(id);
	}
	
	@GetMapping("/customer")
	public List<Customer> allfetch(){
		return custservice.allfetch();
	}
}
