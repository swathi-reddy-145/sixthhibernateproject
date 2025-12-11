package com.kodnest.sixthhibernateproject;


import java.util.List;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table

public class KodnestStudent {
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
      int id;
      @Column
      String name;
      @Column
      String email;
      @Column
      String phone;
      
      @OneToMany(mappedBy= "kodnestStudent", cascade = CascadeType.ALL)

      
      List<Course>course;

	  /**
 	  * 
 	  */
	  public KodnestStudent() {
		// TODO Auto-generated constructor stub
	  }

	  /**
 	  * @param id
 	  * @param name
 	  * @param email
 	  * @param phone
 	  * @param course
 	  */
	  public KodnestStudent(int id, String name, String email, String phone, List<Course> course) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.course = course;
	  }

	  /**
 	  * @param name
 	  * @param email
 	  * @param phone
 	  * @param course
 	  */
	  public KodnestStudent(String name, String email, String phone, List<Course> course) {
		super();
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.course = course;
	  }

	  /**
 	  * @param name
 	  * @param email
 	  * @param phone
 	  */
	  public KodnestStudent(String name, String email, String phone) {
		super();
		this.name = name;
		this.email = email;
		this.phone = phone;
	  }

	  public int getId() {
		  return id;
	  }

	  public void setId(int id) {
		  this.id = id;
	  }

	  public String getName() {
		  return name;
	  }

	  public void setName(String name) {
		  this.name = name;
	  }

	  public String getEmail() {
		  return email;
	  }

	  public void setEmail(String email) {
		  this.email = email;
	  }

	  public String getPhone() {
		  return phone;
	  }

	  public void setPhone(String phone) {
		  this.phone = phone;
	  }

	  public List<Course> getCourse() {
		  return course;
	  }

	  public void setCourse(List<Course> course) {
		  this.course = course;
	  }

	  @Override
	  public String toString() {
		return "KodnestStudent [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", course="
				+ course + "]";
	  }

	  @Override
	  public int hashCode() {
		return Objects.hash(course, email, id, name, phone);
	  }

	  @Override
	  public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		KodnestStudent other = (KodnestStudent) obj;
		return Objects.equals(course, other.course) && Objects.equals(email, other.email) && id == other.id
				&& Objects.equals(name, other.name) && Objects.equals(phone, other.phone);
	  }
	  
      
      
      
}