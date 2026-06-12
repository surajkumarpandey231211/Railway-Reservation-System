package dao;

import model.Passenger;
import util.DBConnection;

import java.sql.*;

public class PassengerDAO {

    public void bookTicket(Passenger passenger) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO passengers VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, passenger.getPassengerId());
            ps.setString(2, passenger.getPassengerName());
            ps.setInt(3, passenger.getAge());
            ps.setInt(4, passenger.getTrainId());

            ps.executeUpdate();

            System.out.println(
                    "Ticket Booked Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewPassengers() {

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM passengers");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("passenger_id")
                        + " "
                        + rs.getString("passenger_name")
                        + " "
                        + rs.getInt("age")
                        + " "
                        + rs.getInt("train_id"));
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}