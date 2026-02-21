package com.likith.Entity;

import org.springframework.stereotype.Component;

@Component
public class Bill {

	
	 private double itemTotal;
	    private double deliveryFee;
	    private double platformFee;
	    private double cgst;
	    private double sgst;
	    private double gstTotal;
	    private double toPay;

	    // Getters and Setters

	    public double getItemTotal() {
	        return itemTotal;
	    }

	    public void setItemTotal(double itemTotal) {
	        this.itemTotal = itemTotal;
	    }

	    public double getDeliveryFee() {
	        return deliveryFee;
	    }

	    public void setDeliveryFee(double deliveryFee) {
	        this.deliveryFee = deliveryFee;
	    }

	    public double getPlatformFee() {
	        return platformFee;
	    }

	    public void setPlatformFee(double platformFee) {
	        this.platformFee = platformFee;
	    }

	    public double getCgst() {
	        return cgst;
	    }

	    public void setCgst(double cgst) {
	        this.cgst = cgst;
	        gstTotal+=cgst;
	    }

	    public double getSgst() {
	        return sgst;
	    }


		public void setSgst(double sgst) {
	        this.sgst = sgst;
	        gstTotal+=sgst;
	    }

	    public double getGstTotal() {
			return gstTotal;
		}

		public void setGstTotal(double gstTotal) {
			this.gstTotal = gstTotal;
		}

		public double getToPay() {
	        return toPay;
	    }

	    public void setToPay(double toPay) {
	        this.toPay = toPay;
	    }
	    
	    
	    @Override
	    public String toString() {
	    	return "Bill [itemTotal=" + itemTotal + ", deliveryFee=" + deliveryFee + ", platformFee=" + platformFee
	    			+ ", cgst=" + cgst + ", sgst=" + sgst + ", toPay=" + toPay + "]";
	    }
	    
	    public Bill() {
	    	super();
	    	// TODO Auto-generated constructor stub
	    }
	    
	    public Bill(double itemTotal, double deliveryFee, double platformFee, double cgst, double sgst, double toPay) {
	    	super();
	    	this.itemTotal = itemTotal;
	    	this.deliveryFee = deliveryFee;
	    	this.platformFee = platformFee;
	    	this.cgst = cgst;
	    	this.sgst = sgst;
	    	gstTotal=cgst+sgst;
	    	this.toPay = toPay;
	    }
}
