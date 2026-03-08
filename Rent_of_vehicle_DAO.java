package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Rent_of_vehicle_DAO extends detail_Rent {
    void insert( detail_Rent dr) throws SQLException {
        Connection con=DBconnect.DBconnect();
        String sql="insert into detail(name,date_time,no_day_rent,vehicle_id,vehicle_name,rent,no_seat,no_cc,total)values(?,?,?,?,?,?,?,?,?)";
        PreparedStatement st=con.prepareStatement(sql);
        st.setString(1,dr.getName());
        st.setString(2,dr.getDate());
        st.setInt(3,dr.getNo_day_rent());
        st.setInt(4,dr.getVehicle_id());
        st.setString(5,dr.getVehicle_name());
        st.setInt(6,dr.getRent());
        st.setInt(7,dr.getNo_seat());
        st.setInt(8,dr.getNo_cc());
        st.setInt(9,dr.getTotal());
        st.execute();
        System.out.println("Successfully Booked");
        con.close();
    }
    void insert_login(detail_login dr) throws SQLException {
        Connection con=DBconnect.DBconnect();
        String sql="insert into login(user_id,password) values(?,?)";
        PreparedStatement st= con.prepareStatement(sql);
        st.setString(1, dr.getUsername());
        st.setString(2, dr.getPassword());
        st.execute();
        System.out.println("Successfully sign in");
        con.close();
    }

    void check(detail_login dr) throws SQLException {
        Connection con=DBconnect.DBconnect();
        String sql= "Select ? from login;";
        PreparedStatement st= con.prepareStatement(sql);
        st.setString(1, dr.getUsername());
        st.execute();
        System.out.println("user is exist");
        con.close();
    }
}
