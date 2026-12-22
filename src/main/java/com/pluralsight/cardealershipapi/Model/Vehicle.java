package com.pluralsight.cardealershipapi.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles") //the name of the table so spring recognisez it
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer vin;

    @Column(name = "model_year") // the word "year" is a reserved word in H2
    private int year;

    private String make;
    private String model;
    private String vehicleType;
    private String color;
    private int odometer;
    private double price;


    //many vehicles belong to one dealership
    @ManyToOne
    @JoinColumn(name = "dealership_id")
    private Dealership dealership;


    public Vehicle() {
    }

    public Integer getVin() {
        return vin;
    }

    public void setVin(Integer vin) {
        this.vin = vin;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}