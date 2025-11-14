package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ticket {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	private int bookingid;
	private int movieId;
	private String cusname;
	private long mobilenumber;
	private int numberofticket;
	private LocalDate bookdate;
	private LocalDate showdate;
	private String moviename;
	public int getBookingid() {
		return bookingid;
	}
	public void setBookingid(int bookingid) {
		this.bookingid = bookingid;
	}
	public int getMovieId() {
		return movieId;
	}
	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}
	public String getCusname() {
		return cusname;
	}
	public void setCusname(String cusname) {
		this.cusname = cusname;
	}
	public long getMobilenumber() {
		return mobilenumber;
	}
	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	public int getNumberofticket() {
		return numberofticket;
	}
	public void setNumberofticket(int numberofticket) {
		this.numberofticket = numberofticket;
	}
	public LocalDate getBookdate() {
		return bookdate;
	}
	public void setBookdate(LocalDate bookdate) {
		this.bookdate = bookdate;
	}
	public LocalDate getShowdate() {
		return showdate;
	}
	public void setShowdate(LocalDate showdate) {
		this.showdate = showdate;
	}
	public String getMoviename() {
		return moviename;
	}
	public void setMoviename(String moviename) {
		this.moviename = moviename;
	}
	public Ticket(int bookingid, int movieId, String cusname, long mobilenumber, int numberofticket, LocalDate bookdate,
			LocalDate showdate, String moviename) {
		super();
		this.bookingid = bookingid;
		this.movieId = movieId;
		this.cusname = cusname;
		this.mobilenumber = mobilenumber;
		this.numberofticket = numberofticket;
		this.bookdate = bookdate;
		this.showdate = showdate;
		this.moviename = moviename;
	}
	@Override
	public String toString() {
		return "Ticket [bookingid=" + bookingid + ", movieId=" + movieId + ", cusname=" + cusname + ", mobilenumber="
				+ mobilenumber + ", numberofticket=" + numberofticket + ", bookdate=" + bookdate + ", showdate="
				+ showdate + ", moviename=" + moviename + "]";
	}
	public Ticket() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
	