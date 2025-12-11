package com.kodnest.sixthhibernateproject;


import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table


public class Course {
	
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
     int id;
     @Column
     String corse_name;
     @ManyToOne
     @JoinColumn(name="student_id",referencedColumnName="id")
     KodnestStudent kodnestStudent;
	 /**
 	 * 
 	 */
	 public Course() {

		// TODO Auto-generated constructor stub
	 }
	 /**
 	 * @param corse_name
 	 * @param kodnestStudent
 	 */
	 public Course(String corse_name, KodnestStudent kodnestStudent) {
		super();
		this.corse_name = corse_name;
		this.kodnestStudent = kodnestStudent;
	 }
	 /**
 	 * @param id
 	 * @param corse_name
 	 * @param kodnestStudent
 	 */
	 public Course(int id, String corse_name, KodnestStudent kodnestStudent) {
		super();
		this.id = id;
		this.corse_name = corse_name;
		this.kodnestStudent = kodnestStudent;
	 }
	 /**
 	 * @param corse_name
 	 */
	 public Course(String corse_name) {
		super();
		this.corse_name = corse_name;
	 }
	 public int getId() {
		 return id;
	 }
	 public void setId(int id) {
		 this.id = id;
	 }
	 public String getCorse_name() {
		 return corse_name;
	 }
	 public void setCorse_name(String corse_name) {
		 this.corse_name = corse_name;
	 }
	 public KodnestStudent getKodnestStudent() {
		 return kodnestStudent;
	 }
	 public void setKodnestStudent(KodnestStudent kodnestStudent) {
		 this.kodnestStudent = kodnestStudent;
	 }
	 @Override
	 public String toString() {
		return "Course [id=" + id + ", corse_name=" + corse_name + ", kodnestStudent=" + kodnestStudent + "]";
	 }
	 @Override
	 public int hashCode() {
		return Objects.hash(corse_name, id, kodnestStudent);
	 }
	 @Override
	 public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Course other = (Course) obj;
		return Objects.equals(corse_name, other.corse_name) && id == other.id
				&& Objects.equals(kodnestStudent, other.kodnestStudent);
	 }
	 
     
     
     
}