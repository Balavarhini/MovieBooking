package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Movie;
import com.example.demo.entity.Ticket;
import com.example.demo.repository.Bookingbo;
import com.example.demo.repository.MovieBo;

@Service
public class MovieService {
@Autowired
MovieBo mb;
@Autowired
Bookingbo bo;
	public boolean insertMovie(Movie m) {
		boolean b=false;
		try {
			mb.save(m);
		}
		catch(Exception e) {
			b=true;
		}
		return b;
	}
	
	public List<Movie> getAllMovies() {
	
		return mb.findAll();
	}
	
	
	public Movie getMovieById(int id) {
	
		return mb.getById(id);
	}

	public boolean UpdateMovie(Movie m) {
		boolean b=false;
		try {
			mb.save(m);
		}
		catch(Exception e) {
			b=true;
		}
		return b;
	}

	public boolean deletemovie(int id) {
		boolean b=false;
		try {
			mb.deleteById(id);
		}
		catch(Exception e) {
			b=true;
		}
		return b;
	}

	public boolean bookmovie(Ticket bm) {
		boolean b=false;
		try {
			bo.save(bm);
		}
		catch(Exception e) {
			b=true;
		}
		return b;
		
	}
	

	
}
