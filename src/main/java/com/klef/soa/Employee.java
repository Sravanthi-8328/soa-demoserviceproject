package com.klef.soa;


public class Employee 
{
     private int id;
     private String name;
     private String gender;
     private double Salary;
	 public String getName() {
		return name;
	}
	 public void setName(String name) {
		 this.name = name;
	 }
	 public int getId() {
		 return id;
	 }
	 public void setId(int id) {
		 this.id = id;
	 }
	 public String getGender() {
		 return gender;
	 }
	 public void setGender(String gender) {
		 this.gender = gender;
	 }
	 public double getSalary() {
		 return Salary;
	 }
	 public void setSalary(double salary) {
		 Salary = salary;
	 }
	 @Override
	 public String toString() {
		return "Employee [id=" + id + ", gender=" + gender + ", Salary=" + Salary + "]";
	 }
	 
     
}
