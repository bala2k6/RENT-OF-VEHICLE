package org.example;

public class detail_Rent {
    String user_name;
    String name;
    String date;
    int no_day_rent;
    int vehicle_id;
    String vehicle_name;
    int rent;
    int no_seat;
    int no_cc;
    int total;
    public detail_Rent(){

    }
    public detail_Rent(String user_name,String name, String date, int no_cc, int no_seat, int rent, String vehicle_name, int vehicle_id, int no_day_rent, int  total) {
        this.user_name=user_name;
        this.name = name;
        this.date = date;
        this.no_cc = no_cc;
        this.no_seat = no_seat;
        this.rent = rent;
        this.vehicle_name = vehicle_name;
        this.vehicle_id = vehicle_id;
        this.no_day_rent = no_day_rent;
        this.total= total;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getNo_day_rent() {
        return no_day_rent;
    }

    public void setNo_day_rent(int no_day_rent) {
        this.no_day_rent = no_day_rent;
    }

    public int getVehicle_id() {
        return vehicle_id;
    }

    public void setVehicle_id(int vehicle_id) {
        this.vehicle_id = vehicle_id;
    }

    public String getVehicle_name() {
        return vehicle_name;
    }

    public void setVehicle_name(String vehicle_name) {
        this.vehicle_name = vehicle_name;
    }

    public int getRent() {
        return rent;
    }

    public void setRent(int rent) {
        this.rent = rent;
    }

    public int getNo_seat() {
        return no_seat;
    }

    public void setNo_seat(int no_seat) {
        this.no_seat = no_seat;
    }

    public int getNo_cc() {
        return no_cc;
    }

    public void setNo_cc(int no_cc) {
        this.no_cc = no_cc;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }
}
