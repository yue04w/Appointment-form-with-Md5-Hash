package com.va.week6.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.va.week6.model.Appointment;

public class AppointmentDao {

    public int registerAppointment(Appointment appointment) throws ClassNotFoundException {
    	
        int result = 0;
        Md5Hashing md5 = new Md5Hashing();

        // Hash sensitive fields before storing
        String hashedPhone = md5.getMd5(appointment.getPhoneNumber());
        String hashedEmail = md5.getMd5(appointment.getEmail());

        // create SQL statement
        String INSERT_APPOINTMENT_SQL = "INSERT INTO appointments "
                + "(pname, phone_number, department, email, gender, symptoms, date, time) VALUES "
                + "(?, ?, ?, ?, ?, ?, ?, ?);";

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/med",
                "med", "appointment123")) {

            PreparedStatement ps = connection.prepareStatement(INSERT_APPOINTMENT_SQL);

            ps.setString(1, appointment.getPname());      
            ps.setString(2, hashedPhone);                  
            ps.setString(3, appointment.getDepartment());  
            ps.setString(4, hashedEmail);                 
            ps.setString(5, appointment.getGender());     
            ps.setString(6, appointment.getSymptoms());   
            ps.setObject(7, appointment.getDate());       
            ps.setObject(8, appointment.getTime());        

            System.out.println(ps);
            result = ps.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }

        return result;
    }

    private void printSQLException(SQLException ex) {
        for (Throwable e : ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}
