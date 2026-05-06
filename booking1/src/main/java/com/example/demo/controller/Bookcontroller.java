package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Bookingdto;
import com.example.demo.modal.booking;
import com.example.demo.service.bookservice;

@RestController
@RequestMapping("")
public class Bookcontroller {

	@Autowired
	private bookservice bookService;
	
	@GetMapping("/booking/{id}")
	public Bookingdto custwithbooking(@PathVariable int id) {
		return bookService.bookingdto(id);
	}
	
	@PostMapping("/booking")
	public Bookingdto createBooking(@RequestBody Bookingdto bookingdto){
		return bookService.createBooking(bookingdto);
	}
	
//	@PostMapping("/booking")
//	public booking insertbooking(@RequestBody booking booKing) {
//		return bookService.insert(booKing);
//	}
	
	@GetMapping("/booking")
	public  List<Bookingdto> getAllBookingsWithCustomers(){
		return bookService.getAllBookingsWithCustomers();
	}
	
	@PutMapping("/booking/{id}")
	public Bookingdto updateBooking(@PathVariable int id,@RequestBody Bookingdto bookingdto) {
		return bookService.updateBooking(id, bookingdto);
	}
	
	@DeleteMapping("/booking/{id}")
	public String deleteBooking(@PathVariable int id) {
		bookService.deleteBooking(id);
		return "Booking Deleted";
	}
}
