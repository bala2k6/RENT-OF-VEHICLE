package org.example;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        detail_Rent dr = new detail_Rent();
        Rent_of_vehicle_DAO dao = new Rent_of_vehicle_DAO();
        detail_login dl = new detail_login();
        Scanner sc = new Scanner(System.in);
        System.out.println("SIGN IN / SIGN UP");
        System.out.print("Enter your choose like 'sign in=1' or 'sign up=0': ");
        int login = sc.nextInt();
        if (login==0) {
            System.out.print("Enter the User ID: ");
            String user_id = sc.next();
            dl.setUsername(user_id);
            System.out.print("Enter the Password: ");
            String password = sc.next();
            dl.setPassword(password);
            dao.insert_login(dl);
        } else if (login==1) {
            System.out.print("Enter the User ID: ");
            String user_id = sc.next();
            dl.setUsername(user_id);
            dao.check(dl);
            System.out.print("Enter your Name: ");
            String name = sc.next();
            dr.setName(name);
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
            String formattedDateTime = now.format(format);
            dr.setDate(String.valueOf(formattedDateTime));
            System.out.println(dr.getDate());
            vehicle_list vl = new vehicle_list();
            System.out.println("Vechicle List: ");
            System.out.println();
            vl.hero();
            vl.ktm();
            vl.r15();
            vl.BMW();
            vl.benz();
            System.out.print("Choose the Vechicle Id: ");
            int vechicle_id = sc.nextInt();
            dr.setVehicle_id(vechicle_id);
            System.out.print("Enter Number Of Day to rend But Maximum is 2 Day: ");
            int no_day_rent = sc.nextInt();
            dr.setNo_day_rent(no_day_rent);

            if (vechicle_id == 1) {
                dr.setVehicle_name("HERO");
                dr.setRent(200);
                dr.setNo_cc(110);
                if (no_day_rent == 1) {
                    int total = 1 * 200;
                    dr.setTotal(total);
                } else if (no_day_rent == 2) {
                    int total = 2 * 200;
                    dr.setTotal(total);
                } else {
                    System.out.println("Maximum two only exist");
                }
                System.out.println("You choose the vechicle id: " + dr.getVehicle_id());
                System.out.println("Rent for 1 day is " + dr.getRent());
                System.out.println("No cc: " + dr.getNo_cc());
                System.out.println("Number of days you choosed: " + no_day_rent);
                System.out.println("Total amount: " + dr.getTotal());
            } else if (vechicle_id == 2) {
                dr.setVehicle_name("KTM");
                dr.setRent(600);
                dr.setNo_cc(390);
                if (no_day_rent == 1) {
                    int total = 1 * 600;
                    dr.setTotal(600);
                } else if (no_day_rent == 2) {
                    int total = 2 * 600;
                    dr.setTotal(total);
                } else {
                    System.out.println("Maximum two only exist");
                }
                System.out.println("You choose the vechicle id: " + dr.getVehicle_id());
                System.out.println("Rent for 1 day is " + dr.getRent());
                System.out.println("No cc: " + dr.getNo_cc());
                System.out.println("Number of days you choosed: " + no_day_rent);
                System.out.println("Total amount: " + dr.getTotal());

            } else if (vechicle_id == 3) {
                dr.setVehicle_name("R15");
                dr.setRent(400);
                dr.setNo_cc(200);
                if (no_day_rent == 1) {
                    int total = 1 * 400;
                    dr.setTotal(total);
                } else if (no_day_rent == 2) {
                    int total = 2 * 400;
                    dr.setTotal(total);
                } else {
                    System.out.println("Maximum two only exist");
                }
                System.out.println("You choose the vechicle id: " + dr.getVehicle_id());
                System.out.println("Rent for 1 day is " + dr.getRent());
                System.out.println("No cc: " + dr.getNo_cc());
                System.out.println("Number of days you choosed: " + no_day_rent);
                System.out.println("Total amount: " + dr.getTotal());

            } else if (vechicle_id == 4) {
                dr.setVehicle_name("BMW");
                dr.setRent(1000);
                dr.setNo_seat(5);
                if (no_day_rent == 1) {
                    int total = 1 * 1000;
                    dr.setTotal(total);
                } else if (no_day_rent == 2) {
                    int total = 2 * 1000;
                    dr.setTotal(total);
                } else {
                    System.out.println("Maximum two only exist");
                }
                System.out.println("You choose the vechicle id: " + dr.getVehicle_id());
                System.out.println("Rent for 1 day is " + dr.getRent());
                System.out.println("No cc: " + dr.getNo_cc());
                System.out.println("Number of days you choosed: " + no_day_rent);
                System.out.println("Total amount: " + dr.getTotal());

            } else if (vechicle_id == 5) {
                dr.setVehicle_name("BENZ");
                dr.setRent(1500);
                dr.setNo_seat(8);
                if (no_day_rent == 1) {
                    int total = 1 * 1500;
                    dr.setTotal(total);
                } else if (no_day_rent == 2) {
                    int total = 2 * 1500;
                    dr.setTotal(total);
                } else {
                    System.out.println("Maximum two only exist");
                }
                System.out.println("You choose the vechicle id: " + dr.getVehicle_id());
                System.out.println("Rent for 1 day is " + dr.getRent());
                System.out.println("No cc: " + dr.getNo_cc());
                System.out.println("Number of days you choosed: " + no_day_rent);
                System.out.println("Total amount: " + dr.getTotal());

            } else {
                System.out.println("Id does not exist");
            }
            dao.insert(dr);
        }
    }
}