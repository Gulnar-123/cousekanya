package com.symprj.SymbiosisProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Admission {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int admid;
	@NotBlank(message = "Emailid can not be blank")
	@Email(message = "Invalid emailid")
	private String emailid;
	@NotBlank(message = "Coursename can not be blank")
	private String coursename;
	@NotBlank(message = "College Name can not be blank")
	private String collegename;
	@NotBlank(message = "Qualification can not be blank")
	private String qualification;
	public int getAdmid() {
		return admid;
	}
	public void setAdmid(int admid) {
		this.admid = admid;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getCoursename() {
		return coursename;
	}
	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}
	public String getCollegename() {
		return collegename;
	}
	public void setCollegename(String collegename) {
		this.collegename = collegename;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	
	
}
