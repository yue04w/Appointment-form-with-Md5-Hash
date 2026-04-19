package com.va.week6.model;
import java.time.*;


public class Appointment {
	
	 private String Pname;          
	 private String PhoneNumber;
	 private String Department;
	 private String Email;
	 private String Gender;
	 private String Symptoms;
	 private LocalDate Date;       
	 private LocalTime Time;
	 
	 
	 public String getPname() {
		 return Pname;
	 }
	 public void setPname(String pname) {
		 Pname = pname;
	 }
	 public String getPhoneNumber() {
		 return PhoneNumber;
	 }
	 public void setPhoneNumber(String phoneNumber) {
		 PhoneNumber = phoneNumber;
	 }
	 public String getDepartment() {
		 return Department;
	 }
	 public void setDepartment(String department) {
		 Department = department;
	 }
	 public String getEmail() {
		 return Email;
	 }
	 public void setEmail(String email) {
		 Email = email;
	 }
	 public String getGender() {
		 return Gender;
	 }
	 public void setGender(String gender) {
		 Gender = gender;
	 }
	 public String getSymptoms() {
		 return Symptoms;
	 }
	 public void setSymptoms(String symptoms) {
		 Symptoms = symptoms;
	 }
	 public LocalDate getDate() {
		 return Date;
	 }
	 public void setDate(LocalDate date) {
		 Date = date;
	 }
	 public LocalTime getTime() {
		 return Time;
	 }
	 public void setTime(LocalTime time) {
		 Time = time;
	 }  
	 	
}
