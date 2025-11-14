package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Movie {
@Id
@GeneratedValue(strategy=GenerationType.SEQUENCE)

private int movieId;
private String direction;
private String language;
private String movieName;
private LocalDate releaseDate;
public int getMovieId() {
	return movieId;
}
public void setMovieId(int movieId) {
	this.movieId = movieId;
}
public String getDirection() {
	return direction;
}
public void setDirection(String direction) {
	this.direction = direction;
}
public String getLanguage() {
	return language;
}
public void setLanguage(String language) {
	this.language = language;
}
public String getMovieName() {
	return movieName;
}
public void setMovieName(String movieName) {
	this.movieName = movieName;
}
public LocalDate getReleaseDate() {
	return releaseDate;
}
public void setReleaseDate(LocalDate releaseDate) {
	this.releaseDate = releaseDate;
}
public Movie(int movieId, String direction, String language, String movieName, LocalDate releaseDate) {
	super();
	this.movieId = movieId;
	this.direction = direction;
	this.language = language;
	this.movieName = movieName;
	this.releaseDate = releaseDate;
}
public Movie() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Movie [movieId=" + movieId + ", direction=" + direction + ", language=" + language + ", movieName="
			+ movieName + ", releaseDate=" + releaseDate + "]";
}



}
