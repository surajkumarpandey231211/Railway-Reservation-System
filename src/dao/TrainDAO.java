package dao;

import model.Train;
import util.DBConnection;

import java.sql.*;

public class TrainDAO {

    public void addTrain(Train train) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO trains VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, train.getTrainId());
            ps.setString(2, train.getTrainName());
            ps.setString(3, train.getSource());
            ps.setString(4, train.getDestination());

            ps.executeUpdate();

            System.out.println("Train Added Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTrains() {

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM trains");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("train_No")
                        + " "
                        + rs.getString("train_name")
                        + " "
                        + rs.getString("source_station")
                        + " "
                        + rs.getString("destination_station"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}