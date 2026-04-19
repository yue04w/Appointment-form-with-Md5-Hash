package com.va.week6.servlet;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.va.week6.dao.AppointmentDao;
import com.va.week6.dao.Md5Hashing;
import com.va.week6.model.Appointment;

/**
 * Servlet implementation class AppointmentServlet
 */
@WebServlet("/AppointmentServlet")
public class AppointmentServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private AppointmentDao apptDao;

	public void init() {
		apptDao = new AppointmentDao();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		//Md5Hashing m1 = new Md5Hashing();

		String pname = request.getParameter("Pname");
		String phoneNumber = request.getParameter("PhoneNumber");
		String department = request.getParameter("Department");
		String email = request.getParameter("Email");
		String gender = request.getParameter("Gender");
		String symptoms = request.getParameter("Symptom");
		String dateStr = request.getParameter("Date"); // "yyyy-MM-dd"
		String timeStr = request.getParameter("Time"); // "HH:mm"

		LocalDate date = LocalDate.parse(dateStr);
		LocalTime time = LocalTime.parse(timeStr);

		Appointment appt = new Appointment();

		appt.setPname(pname);
		appt.setPhoneNumber(phoneNumber);
		appt.setDepartment(department);
		appt.setEmail(email);
		appt.setGender(gender);
		appt.setSymptoms(symptoms);
		appt.setDate(date);
		appt.setTime(time);

		try {
			(apptDao).registerAppointment(appt);
		} catch (Exception e) {
			e.printStackTrace();
		}

		response.sendRedirect("Appointment.jsp");
	}
}
