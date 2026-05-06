package com.example.demo.dto;

public class Bookingdto {

	private int Bid;
	private String fname;
	private Customerdto customerdto;

	public int getBid() {
		return Bid;
	}

	public void setBid(int bid) {
		Bid = bid;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public Customerdto getCustomerdto() {
		return customerdto;
	}

	public void setCustomerdto(Customerdto customerdto) {
		this.customerdto = customerdto;
	}

}
