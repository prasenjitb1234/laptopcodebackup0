package com.learn.one2one.entities;

import com.learn.one2one.repository.AddressRepository;
import jakarta.persistence.*;

@Entity
@Table(name="students")
public class Student {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int studentid;
	
	private String name;
	
	private int mobile;

	@OneToOne
	@JoinColumn(name="address_id")
	private Address address;



	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(String name, int mobile, Address address) {
		super();
		this.name = name;
		this.mobile = mobile;
		this.address = address;
	}

	public int getStudentid() {
		return studentid;
	}

	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMobile() {
		return mobile;
	}

	public void setMobile(int mobile) {
		this.mobile = mobile;
	}

	@Override
	public String toString() {
		return "Student [studentid=" + studentid + ", name=" + name + ", mobile=" + mobile + "]";
	}







	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	
	
	

}
