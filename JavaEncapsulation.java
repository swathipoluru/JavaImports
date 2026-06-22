package com.encapsulation;

public class JavaEncapsulation {





		private String carcolore;
		private static String carcompany;
		private double carprice;
		private double carspeed;
	public static void main(String[] args) {
		JavaEncapsulation obj=new JavaEncapsulation();
		obj.setCarcolor("red");
		setCarcompany("TATA");
		obj.setCarprice(450000.0);
		obj.setCarspeed(120.0);
		System.out.println(obj.getCarcolore() );
		System.out.println(obj.getCarcompany() );
		System.out.println(obj.getCarprice() );
		System.out.println(obj.getCarspeed() );
		
		//encapsulation problem                            //wraping the data into single entity
	}
	public void setCarcolor(String color) { 
		carcolore=color;
	}
	public static void setCarcompany(String company) {
		carcompany=company;
	}
	public void setCarprice(double price) {
		if(price>600000 && price <700000) {
			carprice=price;
		}else {
			System.err.println("invalid price");
		}
		
	}
	public void setCarspeed(double speed) {
		if(speed<600000 && speed>700000) {
			carspeed=speed;
		}else {
			System.err.println("invalid");
		}
		
	}

		
	public String getCarcolore() {
		return carcolore;
	}
	public String getCarcompany() {
		return carcompany;
	}
	public double getCarprice() {
		return carprice;
	}
	public double getCarspeed() {
		return carspeed;

	}
	}






