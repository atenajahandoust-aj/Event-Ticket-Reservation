package ir.ticketreservation.repository;

import ir.ticketreservation.databaseconnection.DatabaseConnection;
import ir.ticketreservation.enums.ReservationStatus;
import ir.ticketreservation.exception.ReservationNotFoundException;
import ir.ticketreservation.model.ReservationModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Reservation implements ReservationRepository {

    @Override
    public void cancel(int id) {
        String query = "update reservation set status='CANCELLED' where id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            int i = preparedStatement.executeUpdate();
            if (i != 0) {
                System.out.println("Id " + id + "Deleted");
            } else {
                throw new ReservationNotFoundException();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void save(ReservationModel reservationModel) {
        String query = "insert into reservation(customer_name, customer_phone, event_id, ticket_count, reservation_date, status)values (?,?,?,?,?,?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, reservationModel.getCustomerName());
            preparedStatement.setString(2, reservationModel.getCustomerPhone());
            preparedStatement.setInt(3, reservationModel.getEventId());
            preparedStatement.setInt(4, reservationModel.getTicketCount());
            preparedStatement.setDate(5, reservationModel.getReservationDate());
            preparedStatement.setString(6, reservationModel.getReservationStatus().name());
            int i = preparedStatement.executeUpdate();
            if (i != 0) {
                System.out.println("Reservation Model " + reservationModel + " Save Successfully");
            } else {
                throw new ReservationNotFoundException();
            }
            System.out.println("================================================");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(ReservationModel reservationModel) {
        String query = "update reservation set customer_name=?,customer_phone=?,event_id=?,ticket_count=?,reservation_date=?,status=? where id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, reservationModel.getCustomerName());
            preparedStatement.setString(2, reservationModel.getCustomerPhone());
            preparedStatement.setInt(3, reservationModel.getEventId());
            preparedStatement.setInt(4, reservationModel.getTicketCount());
            preparedStatement.setDate(5, reservationModel.getReservationDate());
            preparedStatement.setString(6, reservationModel.getReservationStatus().name());
            int i = preparedStatement.executeUpdate();
            if (i != 0) {
                System.out.println("Reservation Model " + reservationModel + "Updated Successfully");
            } else {
                throw new ReservationNotFoundException();
            }
            System.out.println("================================================");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void delete(Integer id) {
        String query = "delete from reservation where id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            int i = preparedStatement.executeUpdate();
            if (i != 0) {
                System.out.println("Id " + id + "Deleted");
            } else {
                throw new ReservationNotFoundException();

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public ReservationModel findById(Integer id) {
        System.out.println("****** - Find Reservation By Id - ******");
        String query = "select * from reservation where id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    System.out.println("Reservation Found");
                    return new ReservationModel(
                            resultSet.getInt("id"),
                            resultSet.getString("customer_name"),
                            resultSet.getString("customer_phone"),
                            resultSet.getInt("event_id"),
                            resultSet.getInt("ticket_count"),
                            resultSet.getDate("reservation_date"),
                            ReservationStatus.valueOf(resultSet.getString("status"))
                    );
                } else {
                    throw new ReservationNotFoundException();
                }

            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return null;
    }

    @Override
    public List<ReservationModel> findAll() {
        String query = "select * from reservation";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            List<ReservationModel> reservationList = new ArrayList<>();
            while (resultSet.next()) {
                reservationList.add(new ReservationModel(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        resultSet.getString(3),
                        resultSet.getInt(4),
                        resultSet.getInt(5),
                        resultSet.getDate(6),
                        ReservationStatus.valueOf(resultSet.getString("status")))
                );

            }
            return reservationList;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return List.of();
    }
}


