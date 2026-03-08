package org.example;

import java.util.Scanner;

public class vehicle_list extends detail_Rent{
    Scanner sc=new Scanner(System.in);
      void hero(){
        setVehicle_id(01);
        setVehicle_name("HERO");
        setRent(200);
        setNo_cc(120);
        System.out.println("Vehicle id: "+getVehicle_id());
        System.out.println("Vehicle Name: "+getVehicle_name());
        System.out.println("Rent: "+getRent());
        System.out.println("No CC: "+getNo_cc());
        System.out.println();


    }
    void ktm(){
        setVehicle_id(02);
        setVehicle_name("KTM");
        setRent(600);
        setNo_cc(390);
        System.out.println("Vehicle id: "+getVehicle_id());
        System.out.println("Vehicle Name: "+getVehicle_name());
        System.out.println("Rent: "+getRent());
        System.out.println("No CC: "+getNo_cc());
        System.out.println();

    }
    void r15(){
        setVehicle_id(03);
        setVehicle_name("R15");
        setRent(400);
        setNo_cc(200);
        System.out.println("Vehicle id: "+getVehicle_id());
        System.out.println("Vehicle Name: "+getVehicle_name());
        System.out.println("Rent: "+getRent());
        System.out.println("No CC: "+getNo_cc());
        System.out.println();
    }
    void BMW() {
        setVehicle_id(04);
        setVehicle_name("BMW");
        setRent(1000);
        setNo_seat(5);
        System.out.println("Vehicle id: " + getVehicle_id());
        System.out.println("Vehicle Name: " + getVehicle_name());
        System.out.println("Rent: " + getRent());
        System.out.println("No Seat: " + getNo_seat());
        System.out.println();
    }
    void benz() {
        setVehicle_id(05);
        setVehicle_name("BENZ");
        setRent(1500);
        setNo_seat(8);
        System.out.println("Vehicle id: " + getVehicle_id());
        System.out.println("Vehicle Name: " + getVehicle_name());
        System.out.println("Rent: " + getRent());
        System.out.println("No Seat: " + getNo_seat());
        System.out.println();
    }
}
