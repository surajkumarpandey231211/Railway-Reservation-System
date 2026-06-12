package main;

import dao.TrainDAO;
import dao.PassengerDAO;

import model.Train;
import model.Passenger;

import java.util.Scanner;

public class RailwayReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TrainDAO trainDAO =
                new TrainDAO();

        PassengerDAO passengerDAO =
                new PassengerDAO();

        int choice;

        do {

            System.out.println("\n===== RAILWAY RESERVATION SYSTEM =====");

            System.out.println("1. Add Train");
            System.out.println("2. View Trains");
            System.out.println("3. Book Ticket");
            System.out.println("4. View Passengers");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Train ID: ");
                    int trainId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Train Name: ");
                    String trainName = sc.nextLine();

                    System.out.print("Source: ");
                    String source = sc.nextLine();

                    System.out.print("Destination: ");
                    String destination = sc.nextLine();

                    Train train =
                            new Train(
                                    trainId,
                                    trainName,
                                    source,
                                    destination
                            );

                    trainDAO.addTrain(train);

                    break;

                case 2:

                    trainDAO.viewTrains();

                    break;

                case 3:

                    System.out.print("Passenger ID: ");
                    int pid = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Passenger Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    System.out.print("Train ID: ");
                    int tid = sc.nextInt();

                    Passenger passenger =
                            new Passenger(
                                    pid,
                                    pname,
                                    age,
                                    tid
                            );

                    passengerDAO.bookTicket(passenger);

                    break;

                case 4:

                    passengerDAO.viewPassengers();

                    break;

                case 5:

                    System.out.println("Thank You");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 5);

        sc.close();
    }
}