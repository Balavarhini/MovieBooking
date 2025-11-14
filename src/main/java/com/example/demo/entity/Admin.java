package com.example.demo.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Admin {
	@Id
	@Email
	private String email;
	private String gender;
	private String location;
	@NotBlank(message="Name cannot be null")
	@Size(min=3,message="Name has minimum 3 letters")
	private String name;
	@Size(min=6,max=9,message="Password should of 6 to 9 character")
	@NotBlank(message="password cannot be blank")
	private String password;
	@Max(message="should greater than 50", value = 50)
	@Min(value= 18,message="should not be less than 18")
	private String age;
	private String userType;
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getUserType() {
		return userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}
	@Override
	public String toString() {
		return "User [email=" + email + ", gender=" + gender + ", location=" + location + ", name=" + name
				+ ", password=" + password + ", age=" + age + ", userType=" + userType + "]";
	}
	public Admin(String email, String gender, String location, String name, String password, String age,
			String userType) {
		super();
		this.email = email;
		this.gender = gender;
		this.location = location;
		this.name = name;
		this.password = password;
		this.age = age;
		this.userType = userType;
	}
	public Admin() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}