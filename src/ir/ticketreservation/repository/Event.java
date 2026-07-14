package ir.ticketreservation.repository;

import java.sql.*;


import ir.ticketreservation.databaseconnection.DatabaseConnection;
import ir.ticketreservation.enums.EventStatus;
import ir.ticketreservation.exception.EventNotFoundException;
import ir.ticketreservation.model.EventModel;

import java.util.ArrayList;
import java.util.List;

public class Event implements EventRepository {

    @Override
    public void save(EventModel eventModel) {
        System.out.println("****** - Saving Event - ******");
        String query = "insert into event(title, location, capacity, reserved_count, ticket_price, status) values (?,?,?,?,?,?))";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, eventModel.getTitle());
            preparedStatement.setString(2, eventModel.getLocation());
            preparedStatement.setInt(3, eventModel.getCapacity());
            preparedStatement.setInt(4, eventModel.getReservedCount());
            preparedStatement.setDouble(5, eventModel.getTicketPrice());
            preparedStatement.setString(6, eventModel.getStatus().name());
            preparedStatement.executeUpdate();
            System.out.println("================================================");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void update(EventModel eventModel) {
        System.out.println("****** - Updating Event - ******");
        String query = "update event set title=?,location=?,capacity=?,reserved_count=?,ticket_price=?,status=? where id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, eventModel.getTitle());
            preparedStatement.setString(2, eventModel.getLocation());
            preparedStatement.setInt(3, eventModel.getCapacity());
            preparedStatement.setInt(4, eventModel.getReservedCount());
            preparedStatement.setDouble(5, eventModel.getTicketPrice());
            preparedStatement.setString(6, eventModel.getStatus().name());
            preparedStatement.setInt(7, eventModel.getId());
            int i = preparedStatement.executeUpdate();
            if (i != 0) {
                System.out.println("Event Model " + eventModel + "Updated Successfully");
            } else {
                throw new EventNotFoundException("Event" + eventModel + "Not Found");

            }
            System.out.println("================================================");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void delete(Integer id) {
        System.out.println("****** - Delete Event By Id - ******");
        String query = "delete from event where id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            int i = preparedStatement.executeUpdate();
            if (i != 0) {
                System.out.println("Id " + id + "Deleted");
            } else {
                throw new EventNotFoundException("Event not found with id: " + id);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    @Override
    public EventModel findById(Integer id) {
        System.out.println("****** - Find Event By Id - ******");
        String query = "select * from event where id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    System.out.println("Event Found");

                    return new EventModel(
                            resultSet.getInt("id"),
                            resultSet.getString("title"),
                            resultSet.getString("location"),
                            resultSet.getInt("capacity"),
                            resultSet.getInt("reserved_count"),
                            resultSet.getDouble("ticket_price"),
                            EventStatus.valueOf(resultSet.getString("status"))

                    );
                } else {
                    throw new EventNotFoundException("Event not found with id: " + id);
                }
            }

        } catch (SQLException exception) {
            exception.printStackTrace();
        }
        return null;
    }

    @Override
    public List<EventModel> findAll() {
        String query = "select * from event";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            List<EventModel> eventList = new ArrayList<>();
            while (resultSet.next()) {
                eventList.add(new EventModel(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("description"),
                        resultSet.getInt("capacity"),
                        resultSet.getInt("reserved_capacity"),
                        resultSet.getDouble("price"),
                        EventStatus.valueOf(resultSet.getString("status").toUpperCase())
                ));
            }
            return eventList;
        } catch (SQLException | IllegalArgumentException e) {
            throw new RuntimeException("Failed to find all events", e);

        }

    }
}
