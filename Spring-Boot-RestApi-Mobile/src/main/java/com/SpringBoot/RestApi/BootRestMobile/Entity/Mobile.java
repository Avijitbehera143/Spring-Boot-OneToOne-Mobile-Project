package com.SpringBoot.RestApi.BootRestMobile.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="mobile")
public class Mobile {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="mobile_id")
	private int id;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JsonManagedReference
	private Name name;
	
	private double price;
	
	public Mobile() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Mobile(int id, Name name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Name getName() {
		return name;
	}
	public void setName(Name name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Mobile [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
	
	

}
