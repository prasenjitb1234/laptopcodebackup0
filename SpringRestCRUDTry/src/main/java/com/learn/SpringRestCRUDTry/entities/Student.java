package com.learn.SpringRestCRUDTry.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private int rollNo;
	@Column
	private String name;
	@Column
	private String branch;
	@Column
	private float percentage;

	// getter setter

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public float getPercentage() {
		return percentage;
	}

	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", branch=" + branch + ", percentage=" + percentage
				+ "]";
	}

	public Student(String name, String branch, float percentage) {
		super();
		this.name = name;
		this.branch = branch;
		this.percentage = percentage;
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

}
