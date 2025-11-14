package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.entity.Movie;
import com.example.demo.entity.Ticket;
import com.example.demo.entity.Admin;
import com.example.demo.repository.Bookingbo;
import com.example.demo.repository.MovieBo;
import com.example.demo.repository.UserBo;
import com.example.demo.service.MovieService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class MovieController {
	@Autowired
	MovieBo mb;
	@Autowired
	MovieService ms;
	@Autowired 
	UserBo ub;
	@Autowired
	Bookingbo bm;
	
@RequestMapping("/")
public ModelAndView m1() {
	return new ModelAndView("index");
}

@RequestMapping("/index")
public ModelAndView m11() {
	return new ModelAndView("index");
}

@RequestMapping("/addmovie")
public ModelAndView m2(){
	return new ModelAndView("addmovie");
}

@RequestMapping(value="insertMovie",method=RequestMethod.POST)
public ModelAndView insertMovie(HttpServletRequest req) {
	ModelAndView mv=null;//to get the value insert the value
	System.out.println(req.getParameter("mname"));
	String director=req.getParameter("director");
	String language=req.getParameter("lang");
	String movie_name=req.getParameter("mname");
	LocalDate rd=LocalDate.parse(req.getParameter("rdate"));
	Movie m= new Movie(0,director,language,movie_name,rd);//why zero because primary key is movie id
	
	try {
		ms.insertMovie(m);
		mv=new ModelAndView("success");
	}
	catch(Exception e){
		mv=new ModelAndView("error");
	}
	return mv;
	
}
@RequestMapping("/viewmovies")
public ModelAndView getAllMovies(){
	ModelAndView mv=new ModelAndView("viewmovies");
	List<Movie> li=ms.getAllMovies();
	mv.addObject("movie",li);
	return mv;
	}
@RequestMapping("/updatemovie")
public ModelAndView updatemovie(HttpServletRequest req,@RequestParam int id) {
	ModelAndView mv=new ModelAndView("updatemovie");
	Movie m=ms.getMovieById(id);
	mv.addObject("movie",m);
	return mv;
}
@RequestMapping(value="updatemoviedetails",method=RequestMethod.POST)
public ModelAndView updatemoviedetails(HttpServletRequest req) {
	ModelAndView mv=null;
	System.out.println(req.getParameter("mname"));
	String director=req.getParameter("director");
	String language=req.getParameter("lang");
	String movie_name=req.getParameter("mname");
	LocalDate ld=LocalDate.parse(req.getParameter("rdate"));
	Movie m= new Movie(Integer.parseInt(req.getParameter("mid")),director,language,movie_name,ld);
	
	try {
		
		ms.UpdateMovie(m);
		mv=new ModelAndView("success");
	}
	catch(Exception e){
		mv=new ModelAndView("error");
	}
	return mv;
}

@RequestMapping("/register")
public ModelAndView doReg() {
	return new ModelAndView("register");
}
//@RequestMapping(value="insertUser",method=RequestMethod.POST)
//public ModelAndView insertUser(HttpServletRequest req) {
//	ModelAndView mv=null;
//	String email=req.getParameter("email");
//	String gender=req.getParameter("gender");
//    String location=req.getParameter("location");
//    String name=req.getParameter("name");
//    String pass=req.getParameter("pass");
//    String age=req.getParameter("age");
//    User u1=new User(email,gender,location,name,pass,age,"User");
//    ub.save(u1);
//try {
//		
//		mv=new ModelAndView("success");
//	}
//	catch(Exception e){
//		mv=new ModelAndView("error");
//	}
//	return mv;
//}
@RequestMapping(value="insertUser",method=RequestMethod.POST)
public ModelAndView insertUser(@Validated @ModelAttribute("user")Admin u1,BindingResult result) {
	System.out.println("insertUser Method");
	if(result.hasErrors()) {
	System.out.println("hasErrors");
	System.out.println(result.getAllErrors());
	return new ModelAndView("register","error",result.getAllErrors());
	}
	ub.save(u1);
	return new ModelAndView("success!");
	}
@RequestMapping("/login")
public ModelAndView dologin() {
	return new ModelAndView("login");
}

@RequestMapping("checkuser")
public ModelAndView checkuser(HttpServletRequest req, @RequestParam String email, @RequestParam String pass){
	ModelAndView mv=new ModelAndView("login");
	String email1=req.getParameter("email");
	Admin u1=ub.getById(email1);
  //System.out.println(u1.getEmail()+""+email+""+pass+""+email1);
	if(email1.equals(u1.getEmail())) {
		
	
		if(pass.equals(u1.getPassword())) {
			
			mv.addObject("name",u1.getName());
			List<String> languages=mb.getLangauages();
			mv.addObject("languages",languages);
			System.out.println(languages);
			System.out.println("If USER & PASSWORD CORRECT:" +u1.getName());
			mv=new ModelAndView("success");
		}
		else {
			mv=new ModelAndView("login");
		}
	}
		else {
			mv=new ModelAndView("login");
		}
		return mv;
	}



@RequestMapping("/viewlanguages")
public ModelAndView mv1() {
	ModelAndView mv=new ModelAndView("viewlanguages");
	List<String>li=mb.getLangauages();
	mv.addObject("lang",li);
	return mv;
}
@RequestMapping("viewmoviesbylang")
public ModelAndView vm1(@RequestParam String lang) {
	ModelAndView mv=new ModelAndView("viewmoviesbylang");
	List<Movie>li=mb.getMoviesByLanguage(lang);
	mv.addObject("movie",li);
	return mv;
}
@RequestMapping(value="deletemovie",method=RequestMethod.GET)
public ModelAndView deletemovie(HttpServletRequest req) {
	ModelAndView mv=null;
	int did=Integer.parseInt(req.getParameter("id"));
	System.out.println("movieId="+did);
try {
		ms.deletemovie(did);
		mv=new ModelAndView("viewmovies");
		List<Movie> li=ms.getAllMovies();
		System.out.println(li);
		mv.addObject("movie",li);
	}
	catch(Exception e){
		mv=new ModelAndView("error");
	}
	
	return mv;
}
@RequestMapping("/bookmovie")
public ModelAndView bookmovie(HttpServletRequest req,@RequestParam int id) {
	ModelAndView mv=new ModelAndView("bookmovie");
	Movie m=ms.getMovieById(id);
	mv.addObject("movie",m);
	return mv;
}
@RequestMapping(value="bookingmoviedetails",method=RequestMethod.POST)
public ModelAndView bookingmoviedetails(HttpServletRequest req) {
	ModelAndView mv = null;

 
        int movie_id = Integer.parseInt(req.getParameter("movie_id"));
        String cusname = req.getParameter("cusname");
        Long mobilenumber = Long.parseLong(req.getParameter("mobilenumber"));
        Integer numberofticket = Integer.parseInt(req.getParameter("numberofticket"));
        LocalDate bookdate = LocalDate.parse(req.getParameter("bookdate"));
        LocalDate showdate = LocalDate.parse(req.getParameter("showdate"));
        String moviename = req.getParameter("moviename");
         System.out.println(req.getParameter("cusname"));
        Ticket bm = new Ticket(0,movie_id,cusname,mobilenumber,numberofticket,bookdate,showdate,moviename);
        
       
        try {
        ms.bookmovie(bm);
        mv = new ModelAndView("success!");
    } 
    catch (Exception e) {
        mv = new ModelAndView("error");
        }
    return mv;
    }

@RequestMapping("/viewallmovie")
public ModelAndView viewallmovie() {
	ModelAndView mv=new ModelAndView("viewallmovie");
	List<Movie> li=ms.getAllMovies();
	mv.addObject("movie",li);
	return mv;
}
}


