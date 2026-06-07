package com.api1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name  ="dbms")
public class Student {
	
	private Long id;
	private String name;
	private int age;

}
