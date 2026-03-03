package com.kce.bean;

public class FineType {

	private int fineTypeId ;
	private String fineName ;
	private String description  ;
	private double  defaultAmount ;
	public int getFineTypeId() {
		return fineTypeId;
	}
	public void setFineTypeId(int fineTypeId) {
		this.fineTypeId = fineTypeId;
	}
	public String getFineName() {
		return fineName;
	}
	public void setFineName(String fineName) {
		this.fineName = fineName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getDefaultAmount() {
		return defaultAmount;
	}
	public void setDefaultAmount(double defaultAmount) {
		this.defaultAmount = defaultAmount;
	}
	
}
