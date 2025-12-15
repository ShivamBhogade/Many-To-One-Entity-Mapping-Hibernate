package com.HibernateEntityMappingManyToOne;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
	@Column
    String name;
	@Column
    String phone;
	@Column
    String salary;
	@ManyToOne
	@JoinColumn(name="did", referencedColumnName = "id")
    Department department;
public Employee() {
	super();
}
public Employee(int id, String name, String phone, String salary, Department department) {
	super();
	this.id = id;
	this.name = name;
	this.phone = phone;
	this.salary = salary;
	this.department = department;
}
public Employee(String name, String phone, String salary, Department department) {
	super();
	this.name = name;
	this.phone = phone;
	this.salary = salary;
	this.department = department;
}
public Employee(String name, String phone, String salary) {
	super();
	this.name = name;
	this.phone = phone;
	this.salary = salary;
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
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}
public String getSalary() {
	return salary;
}
public void setSalary(String salary) {
	this.salary = salary;
}
public Department getDepartment() {
	return department;
}
public void setDepartment(Department department) {
	this.department = department;
}
@Override
public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", phone=" + phone + ", salary=" + salary + ", department="
			+ department + "]";
}
@Override
public int hashCode() {
	return Objects.hash(department, id, name, phone, salary);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Employee other = (Employee) obj;
	return Objects.equals(department, other.department) && id == other.id && Objects.equals(name, other.name)
			&& Objects.equals(phone, other.phone) && Objects.equals(salary, other.salary);
}



}
