package com.example.code;

public class Hospital {
	int patient_id;
	String patient_name;
	String doj;
	String slot;
	public int getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(int patient_id) {
		this.patient_id = patient_id;
	}
	public String getPatient_name() {
		return patient_name;
	}
	public void setPatient_name(String patient_name) {
		this.patient_name = patient_name;
	}
	public String getDoj() {
		return doj;
	}
	public void setDoj(String doj) {
		this.doj = doj;
	}
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	public Hospital(int patient_id, String patient_name, String doj, String slot) {
		super();
		this.patient_id = patient_id;
		this.patient_name = patient_name;
		this.doj = doj;
		this.slot = slot;
	}

}
