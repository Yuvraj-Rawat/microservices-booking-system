package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.Bookingdto;
import com.example.demo.dto.Customerdto;
import com.example.demo.modal.booking;
import com.example.demo.repo.bookrepo;

@Service
public class bookservice {

	@Autowired
	private bookrepo bookRepo;

	@Autowired
	private WebClient webClient;

	// Insert
//	public booking insert(booking book) {
//		return bookRepo.save(book);
//	}

	public Bookingdto createBooking(Bookingdto bookingdto) {

		if (bookingdto.getCustomerdto() == null || bookingdto.getCustomerdto().getCid() == 0) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Customer ID is required");
		}

		Customerdto customerdto;

		try {
			customerdto = webClient.get()
					.uri("http://localhost:8087/customer/" + bookingdto.getCustomerdto().getCid())
					.retrieve()
					.bodyToMono(Customerdto.class)
					.block();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Customer Service Error");
		}

		booking booKing = new booking();
		booKing.setFname(bookingdto.getFname());
		booKing.setCustomerId(bookingdto.getCustomerdto().getCid());

		booking saved = bookRepo.save(booKing);

		Bookingdto response = new Bookingdto();
		response.setBid(saved.getBid());
		response.setFname(saved.getFname());
		response.setCustomerdto(customerdto);

		return response;
	}

//	public booking update(booking book) {
//		return  book;
//	}
	
	public Bookingdto updateBooking(int id, Bookingdto bookingdto) {
		
		booking existing = bookRepo.findById(id).orElseThrow(()->new RuntimeException("Booking not found"));
		
		if(bookingdto.getCustomerdto() == null || bookingdto.getCustomerdto().getCid() == 0 ) {
			throw new RuntimeException("Customer ID required");
		}
		
		Customerdto customerdto;
		
		try {
			
			customerdto = webClient.get().uri("http://localhost:8087/customer/"+bookingdto.getCustomerdto().getCid())
								   .retrieve()
								   .bodyToMono(Customerdto.class)
								   .block();
		} catch (Exception e) {
			throw new RuntimeException("Customer not found");
		}
		
		existing.setFname(bookingdto.getFname());
		existing.setCustomerId(customerdto.getCid());
		
		booking update = bookRepo.save(existing);
		
		Bookingdto response = new Bookingdto();
		
		response.setBid(update.getBid());
		response.setFname(update.getFname());
		response.setCustomerdto(customerdto);
		
		return response;
	
	}

//	public void delete(int id) {
//		bookRepo.deleteById(id);
//	}
	
	public String deleteBooking(int id) {
		
		booking existing = bookRepo.findById(id).orElseThrow(()->new RuntimeException("Booking ID not Found"));
		
		bookRepo.delete(existing);
		
		return "Booking deleted Successfully";
		
	}

	// Single fetch
	public Bookingdto bookingdto(int id) {

		booking booKing = bookRepo.findById(id).orElseThrow(() -> new RuntimeException("Booking Id not Found"));

		Customerdto customerdto = webClient.get().uri("http://localhost:8087/customer/" + booKing.getCustomerId())
				.retrieve().bodyToMono(Customerdto.class).block();

		Bookingdto bookcust = new Bookingdto();

		bookcust.setBid(booKing.getBid());
		bookcust.setFname(booKing.getFname());
		bookcust.setCustomerdto(customerdto);

		return bookcust;

	}

	// All fetch
	public List<Bookingdto> getAllBookingsWithCustomers() {

		List<booking> booKing = bookRepo.findAll();

		List<Bookingdto> result = new ArrayList<>();

		for (booking b : booKing) {

			Customerdto customerdto = webClient.get().uri("http://localhost:8087/customer/" + b.getCustomerId())
					.retrieve().bodyToMono(Customerdto.class).block();

			Bookingdto bookcust = new Bookingdto();

			bookcust.setBid(b.getBid());
			bookcust.setFname(b.getFname());
			bookcust.setCustomerdto(customerdto);

			result.add(bookcust);
		}

		return result;

	}

	/*
	 * 
	 * get - data get
	 * 
	 * 
	 * uri - api call
	 * 
	 * retrive - response save/store
	 * 
	 * bodytomono - DTO
	 * 
	 * block - webclient is async so we have to block it
	 * 
	 */

}
