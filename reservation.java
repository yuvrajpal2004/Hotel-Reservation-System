 // hotel room reservation system .......!!!!!!!
import java.sql.*;
import java.util.Scanner;

public class reservation {
    public static void main(String[] args) throws ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        String url = "jdbc:mysql://localhost:3306/hoteldb";
        String username = "root";
        String password = "Apal@2004";

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("connectin Established !!!");
            while (true){
                System.out.println();
                System.out.println("Hotel Management System: --------------------------------------::::::");
                Scanner scanner = new Scanner(System.in);
                System.out.println("1. Reserve a room: ");
                System.out.println("2. View reservation: ");
                System.out.println("3. get room number: ");
                System.out.println("4. update reservation: ");
                System.out.println("5. delete reservation: ");
                System.out.println("0. exit");
                int choice=scanner.nextInt();
                switch (choice){
                    case 1:
                        reserveRoom(connection,scanner);
                        break;
                    case 2:
                        viewReservations(connection);
                        break;
                    case 3:
                        getRoomNumber(connection, scanner);
                        break;
                    case 4:
                        updateReservation(connection,scanner);
                        break;
                    case 5:
                        deleteReservation(connection, scanner);
                        break;
                    case 0:
                        exit();
                        scanner.close();
                        return;
                    default:
                        System.out.println("invalid choice. Try again.");
                }
            }


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void reserveRoom(Connection connection, Scanner scanner) {
        try {
            System.out.println("Enter guest name: ");
            String guestName = scanner.next();
            scanner.nextLine();
            System.out.println("Enter room no.: ");
            int roomNo = scanner.nextInt();
            System.out.println("Enter contect number: ");
            String contectNumber = scanner.next();

            String sql = " INSERT INTO reservation(guest_name, room_number, contect_number)" + "VALUES('" + guestName + "', '" + roomNo + "', '" + contectNumber + "')";
            try (Statement statement = connection.createStatement()) {

                int rowAffected = statement.executeUpdate(sql);
                if (rowAffected > 0) {
                    System.out.println("reservation successful !!!");
                } else {
                    System.out.println("Reservation failed !!");
                }
            }


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // view Reservation
    private static void viewReservations(Connection connection){
     String sql="SELECT reservation_id, guest_name, room_number, contect_number, resrvation_date from reservation";
      try(Statement statement=connection.createStatement();
       ResultSet resultSet=statement.executeQuery(sql)){
          while(resultSet.next()){
              int reservation_id=resultSet.getInt("reservation_id");
              String guestName=resultSet.getNString("guest_name");
              int room_number=resultSet.getInt("room_number");
              String contactNo=resultSet.getString("contect_number");
              String reservation_date=resultSet.getTimestamp("resrvation_date").toString();
              System.out.println();
              System.out.println();
              System.out.println("reservation id: "+ reservation_id);
              System.out.println("guest name: " + guestName);
              System.out.println("room no.: " + room_number);
              System.out.println("contect no.: "+ contactNo);
              System.out.println("reservation date: "+ reservation_date);
          }

      }catch (SQLException e){
          System.out.println(e.getMessage());
      }

    }

    // get room number
    private  static  void getRoomNumber(Connection connection , Scanner scanner){
        try{
            System.out.println("Enter the reservation id: ");
            int reservation_id=scanner.nextInt();
            System.out.println("Enter the guest name: ");
            String guestName=scanner.next();

            String sql="SELECT room_number FROM reservation WHERE " +
                    "reservation_id = "+ reservation_id + " AND guest_name = '" + guestName + "'";
            try(Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery(sql)) {
                if (resultSet.next()){
                    int roomNumber = resultSet.getInt("room_number");
                System.out.println("the room number of reservation id '" + reservation_id + "' and guest name '" + guestName + "'  is : " + roomNumber);
            }else{
                    System.out.println("reservation not found for the given id and guest name. ");
                }
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    // update reservation
    private static void updateReservation(Connection connection, Scanner scanner){
        try{
            System.out.println(" enter the reservation id: ");
            int reservation_id=scanner.nextInt();

            if(!rservationExistet(connection, reservation_id)){
                System.out.println("reservation nt found for the given id .");
                return;
            }

            System.out.println("Enter new guest name: ");
            String newGuestName=scanner.next();
            scanner.nextLine();
            System.out.println("Enter new Contact no.: ");
            String newContact=scanner.next();
            scanner.nextLine();

            String sql="UPDATE reservation SET guest_name = '" + newGuestName + "', " +
                    "contect_number = '" + newContact + "' " + " WHERE reservation_id= "+ reservation_id;

            try(Statement statement=connection.createStatement()){
                int rowAffected=statement.executeUpdate(sql);
                if(rowAffected>0){
                    System.out.println("reservation update successful ..");
                }else{
                    System.out.println("reservation update failed!!! ");
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    // delete reservation
    private  static  void deleteReservation(Connection connection , Scanner scanner){
        try{
            System.out.println("Enter the reservation id: ");
            int reservation_id=scanner.nextInt();

            if(!rservationExistet(connection, reservation_id)){
                System.out.println("reservation nt found for the given id .");
                return;
            }

             String sql="DELETE FROM reservation WHERE reservation_id = " + reservation_id;
            try(Statement statement=connection.createStatement()) {
                int rowAffected = statement.executeUpdate(sql);
                if (rowAffected > 0) {
                    System.out.println("reservation delete successful ..");
                } else {
                    System.out.println("reservation delete failed!!! ");
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    // check id present or not
    private static boolean rservationExistet(Connection connection, int reservation_id){
        try{
            String sql="SELECT reservation_id FROM reservation WHERE reservation_id = "+ reservation_id ;
            try(Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery(sql)){
                return resultSet.next();
            }
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    // exit resevation system .....
    private  static  void exit() {
       try{
           System.out.print("Exiting from hotel Reservation System");
           int i=5;
           while (i!=0){
               System.out.print(".");
               Thread.sleep(500);
               i--;
           }
           System.out.println();
           System.out.println("ThankYOU For Using Reservation System.!!!");
       }catch (InterruptedException e){
           System.out.println(e.getMessage());
       }

    }

}
