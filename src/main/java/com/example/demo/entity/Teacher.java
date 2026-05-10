package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Table(name = "Teachers")  
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor 
	public class Teacher {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String subject;
	private String email;


	public Teacher() {}


	public Teacher(String name, String subject, String email) {
	this.name = name;
	this.subject = subject;
	this.email = email;
	}


	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }


	public String getName() { return name; }
	public void setName(String name) { this.name = name; }


	public String getSubject() { return subject; }
	public void setSubject(String subject) { this.subject = subject; }


	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	}

