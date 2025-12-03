package com.example.demo;

public class student 
{

	private String name;
	private int id;
	private address ad;
	public student(String name, int id, address ad) {
	
		this.name = name;
		this.id = id;
		this.ad = ad;
	}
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
	public address getAd() {
		return ad;
	}
	public void setAd(address ad) {
		this.ad = ad;
	}
	@Override
	public String toString() {
		return "student [name=" + name + ", id=" + id + ", ad=" + ad + "]";
	}
	
}
