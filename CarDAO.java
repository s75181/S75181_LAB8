/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DAO;

import com.Model.Car;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarDAO {

    private String jdbcURL = "jdbc:mysql://localhost:3306/carshop";
    private String jdbcUsername = "root";
    private String jdbcPassword = "1168/Thiru";

    private static final String INSERT_CAR_SQL =
            "INSERT INTO CarPricelist (Brand, Model, Cyclinder, Price) VALUES (?, ?, ?, ?)";

    private static final String SELECT_CAR_BY_ID =
            "SELECT Car_id, Brand, Model, Cyclinder, Price FROM CarPricelist WHERE Car_id=?";

    private static final String SELECT_ALL_CARS =
            "SELECT * FROM CarPricelist";

    private static final String DELETE_CAR_SQL =
            "DELETE FROM CarPricelist WHERE Car_id=?";

    private static final String UPDATE_CAR_SQL =
            "UPDATE CarPricelist SET Brand=?, Model=?, Cyclinder=?, Price=? WHERE Car_id=?";

    public CarDAO() {
    }

    protected Connection getConnection() {

        Connection connection = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    jdbcURL,
                    jdbcUsername,
                    jdbcPassword);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }

    // INSERT
    public void insertCar(Car car) throws SQLException {

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(INSERT_CAR_SQL)) {

            preparedStatement.setString(1, car.getBrand());
            preparedStatement.setString(2, car.getModel());
            preparedStatement.setInt(3, car.getCyclinder());
            preparedStatement.setDouble(4, car.getPrice());

            preparedStatement.executeUpdate();
        }
    }

    // SELECT BY ID
    public Car selectCar(int car_id) {

        Car car = null;

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(SELECT_CAR_BY_ID)) {

            preparedStatement.setInt(1, car_id);

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {

                String brand = rs.getString("Brand");
                String model = rs.getString("Model");
                int cyclinder = rs.getInt("Cyclinder");
                double price = rs.getDouble("Price");

                car = new Car(
                        car_id,
                        brand,
                        model,
                        cyclinder,
                        price);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return car;
    }

    // SELECT ALL
    public List<Car> selectAllCars() {

        List<Car> cars = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(SELECT_ALL_CARS)) {

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {

                int car_id = rs.getInt("Car_id");
                String brand = rs.getString("Brand");
                String model = rs.getString("Model");
                int cyclinder = rs.getInt("Cyclinder");
                double price = rs.getDouble("Price");

                cars.add(new Car(
                        car_id,
                        brand,
                        model,
                        cyclinder,
                        price));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cars;
    }

    // DELETE
    public boolean deleteCar(int car_id) throws SQLException {

        boolean rowDeleted;

        try (Connection connection = getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(DELETE_CAR_SQL)) {

            statement.setInt(1, car_id);

            rowDeleted = statement.executeUpdate() > 0;
        }

        return rowDeleted;
    }

    // UPDATE
    public boolean updateCar(Car car) throws SQLException {

        boolean rowUpdated;

        try (Connection connection = getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(UPDATE_CAR_SQL)) {

            statement.setString(1, car.getBrand());
            statement.setString(2, car.getModel());
            statement.setInt(3, car.getCyclinder());
            statement.setDouble(4, car.getPrice());
            statement.setInt(5, car.getCar_id());

            rowUpdated = statement.executeUpdate() > 0;
        }

        return rowUpdated;
    }
}