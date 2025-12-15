package com.HibernateEntityMappingManyToOne;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    		Scanner sc = new Scanner(System.in);
        System.out.println("Enter department details to add name and location:");
        Department department = new Department(sc.next(),sc.next());
        
        System.out.println("Enter employee details to add name, phone and salary:");

        Employee employee1 = new Employee(sc.next(),sc.next(),sc.next());
        Employee employee2 = new Employee(sc.next(),sc.next(),sc.next());
        Employee employee3 = new Employee(sc.next(),sc.next(),sc.next());
        employee1.setDepartment(department);
        employee2.setDepartment(department);
        	employee3.setDepartment(department);
        	
        	List<Employee> employees = new ArrayList();
        	employees.add(employee1);
        	employees.add(employee2);
        	employees.add(employee3);
        	
        	department.setEmployees(employees);
        	
        	// load hibernate configuration and build session factory
        	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        	// open session
        	Session session = factory.openSession();
        	
        	// begin transaction
        	Transaction transaction =session.beginTransaction();
        	
        	// save department
        	session.persist(department);
        	
        	// commit transaction
        	transaction.commit();
        	
        	// close session
        	session.close();
        	
        	// close factory
        	factory.close();
        	
        	// close scanner
        	sc.close();
        	System.out.println("Data inserted successfully");
        	
        	
        	
    }
}
