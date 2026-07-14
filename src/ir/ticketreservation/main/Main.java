package ir.ticketreservation.main;

import ir.ticketreservation.model.EventModel;
import ir.ticketreservation.model.ReservationModel;
import ir.ticketreservation.report.ReportService;
import ir.ticketreservation.service.EventService;
import ir.ticketreservation.service.ReservationService;

import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EventService eventService = new EventService();
        ReservationService reservationService = new ReservationService();
        ReportService reportService = new ReportService();

        while (true) {
            System.out.println("===== Event Ticket Reservation System =====");

            System.out.println("1. Create Event");

            System.out.println("2. Show All Events");

            System.out.println("3. Update Event");

            System.out.println("4. Cancel Event");

            System.out.println("5. Create Reservation");

            System.out.println("6. Cancel Reservation");

            System.out.println("7. Show All Reservations");

            System.out.println("8. Reports");

            System.out.println("9. Exit");

            System.out.print(" Choose: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    EventModel eventModel1 = new EventModel();
                    System.out.println("Enter title");
                    eventModel1.setTitle(scanner.next());

                    System.out.println("Enter location");
                    eventModel1.setLocation(scanner.next());

                    System.out.println("Enter capacity");
                    eventModel1.setCapacity(scanner.nextInt());

                    System.out.println("Enter ticket price");
                    eventModel1.setTicketPrice(scanner.nextDouble());

                    eventService.createEvent(eventModel1);

                    System.out.println("Event created");

                    break;

                case 2:
                    System.out.println("All events");
                    System.out.println(eventService.findAll());

                    break;

                case 3:
                    scanner.nextLine();
                    EventModel eventModel2 = new EventModel();

                    System.out.println("Enter Id: ");
                    eventModel2.setId(scanner.nextInt());

                    System.out.println("Enter title: ");
                    eventModel2.setTitle(scanner.next());

                    System.out.println("Enter location: ");
                    eventModel2.setLocation(scanner.next());

                    System.out.println("Enter capacity: ");
                    eventModel2.setCapacity(scanner.nextInt());

                    System.out.println("Reserved Count: ");
                    eventModel2.setReservedCount(scanner.nextInt());

                    System.out.println("Enter ticket price: ");
                    eventModel2.setTicketPrice(scanner.nextDouble());

                    eventService.updateEvent(eventModel2);
                    System.out.println("Event Updated");

                    break;

                case 4:
                    System.out.println("Event Id: ");
                    int eventId = scanner.nextInt();
//                                eventService.cancelEvent();

                case 5:
                    scanner.nextLine();
                    ReservationModel reservationModel = new ReservationModel();
                    System.out.println("Customer Name: ");
                    reservationModel.setCustomerName(scanner.next());

                    System.out.println("Customer Phone: ");
                    reservationModel.setCustomerPhone(scanner.next());

                    System.out.println("Event Id: ");
                    reservationModel.setEventId(scanner.nextInt());

                    System.out.println("Ticket Count: ");
                    reservationModel.setTicketCount(scanner.nextInt());

//                    reservationModel.setReservationDate(Date.now);
                    reservationService.existReservation(reservationModel);
                    System.out.println("Reservation created");

                    break;

                case 6:
                    System.out.println("Reservation Id: ");
                    int reservationId = scanner.nextInt();
//                        reservationService.cancelReservation(reservationId);
                    System.out.println("Reservation Cancelled: ");
                    break;

                case 7:

                    reservationService.findAll().forEach(System.out::println);
                    break;

                case 8:
                    System.out.println("Active Events: " + reportService.totalActiveEvents(eventService.findAll()));

                    System.out.println("Most Expensive Event: " + reportService.mostExpensiveEvent(eventService.findAll()));

                    System.out.println("Average Ticket Price: " + reportService.averageTicketPrice(eventService.findAll()));

                    System.out.println("Active Reservation: " + reportService.activeReservations(reservationService.findAll()));

                    System.out.println("Full Booked Events");
                    System.out.println(reportService.fullyBookedEvents(eventService.findAll()));
                    break;

                case 9:
                    System.out.println("Exit!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }

        }
    }
}



