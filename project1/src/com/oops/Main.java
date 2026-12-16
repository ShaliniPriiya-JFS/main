
package com.oops;

// Parent class
class Device {

    private String brand;
    private double price;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Brand of the device: " + brand);
        System.out.println("Price of the device: " + price);
    }
}

// Child class 1
class Laptop extends Device {

    int ram;
    String processor;

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    void runIDE() {
        System.out.println("The runIDE method is called");
    }

    void compileCode() {
        System.out.println("The compileCode method is called");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("RAM of the laptop: " + ram);
        System.out.println("Processor of the laptop: " + processor);
    }
}

// Child class 2
class Mobile extends Device {

    String camera;
    int battery;

    public String getCamera() {
        return camera;
    }

    public void setCamera(String camera) {
        this.camera = camera;
    }

    public int getBattery() {
        return battery;
    }

    public void setBattery(int battery) {
        this.battery = battery;
    }

    void makeCall() {
        System.out.println("Make call method called");
    }

    void takePhoto() {
        System.out.println("Take photo method called");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Camera: " + camera);
        System.out.println("Battery: " + battery);
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        Laptop l = new Laptop();

        l.runIDE();
        l.compileCode();

        l.setBrand("HP");
        l.setPrice(65000);
        l.setRam(16);
        l.setProcessor("Intel i5");

        System.out.println("\nLaptop Details:");
        l.displayDetails();

        Mobile m = new Mobile();

        m.setBrand("iPhone");
        m.setPrice(55000);
        m.setBattery(5000);
        m.setCamera("48 MP");

        System.out.println("\nMobile Details:");
        m.displayDetails();

       Laptop d1 = new Laptop();

        d1.setBrand("Redmi");
        d1.setPrice(50000);
        
d1.setProcessor("i5");
d1.setRam(512);
        System.out.println("\nDevice 1 Details:");
        d1.displayDetails();

        Device d2 = new Laptop();
        Laptop l1=new Laptop();
        l1.setBrand("Redmi");
        l1.setPrice(50000);
        
l1.setProcessor("i5");
l1.setRam(512);

        d2.setBrand("Realme");
        d2.setPrice(70000);

        System.out.println("\nDevice 2 Details:");
        d2.displayDetails();
    }
}


