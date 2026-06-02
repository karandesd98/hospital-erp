package com.sk.HopitalErp.Entities;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class Patient {

	private Integer p_id;
	private String p_name;
	private String p_add;
	private String p_mobileNo;
	
	@NotNull(message="age is required field")
	@Min(value=10, message = "Age must be at least 10")
	private Integer p_age;
	
	
	public Integer getP_id() {
		return p_id;
	}
	public void setP_id(Integer p_id) {
		this.p_id = p_id;
	}
	public String getP_name() {
		return p_name;
	}
	public void setP_name(String p_name) {
		this.p_name = p_name;
	}
	public String getP_add() {
		return p_add;
	}
	public void setP_add(String p_add) {
		this.p_add = p_add;
	}
	public String getP_mobileNo() {
		return p_mobileNo;
	}
	public void setP_mobileNo(String p_mobileNo) {
		this.p_mobileNo = p_mobileNo;
	}
	public Integer getP_age() {
		return p_age;
	}
	public void setP_age(Integer p_age) {
		this.p_age = p_age;
	}
	
	
	@Override
	public String toString() {
		return "Patient [p_id=" + p_id + ", p_name=" + p_name + ", p_add=" + p_add + ", p_mobileNo=" + p_mobileNo
				+ ", p_age=" + p_age + "]";
	}
	

}
