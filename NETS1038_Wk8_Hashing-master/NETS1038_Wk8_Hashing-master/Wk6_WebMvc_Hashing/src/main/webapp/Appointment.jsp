<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/appointment.css" />
<title>Make an Appointment</title>
</head>
<body>

	<div class="appointment-card">

		<h1>Make an Appointment</h1>
		<span class="heading-divider"></span>

		<form action="<%=request.getContextPath()%>/AppointmentServlet"
			method="post">
			<table class="form-table">

				<tr>
					<td><label for="Pname">Patient Name</label></td>
					<td><input type="text" id="Pname" name="Pname"
						placeholder="Enter patient name" required /></td>
				</tr>

				<tr>
					<td><label for="Date">Select Date</label></td>
					<td><input type="date" id="Date" name="Date" required /></td>
				</tr>

				<tr>
					<td><label for="PhoneNumber">Phone Number</label></td>
					<td><input type="tel" id="PhoneNumber" name="PhoneNumber"
						placeholder="Enter phone number" required /></td>
				</tr>

				<tr>
					<td><label for="Department">Department</label></td>
					<td><select id="Department" name="Department" required>
							<option value="">-- Select Department --</option>
							<option value="Cardiology">Cardiology</option>
							<option value="Neurology">Neurology</option>
							<option value="Orthopedics">Orthopedics</option>
							<option value="Pediatrics">Pediatrics</option>
							<option value="General">General</option>
					</select></td>
				</tr>

				<tr>
					<td><label for="Email">Email</label></td>
					<td><input type="email" id="Email" name="Email"
						placeholder="Enter email address" required /></td>
				</tr>

				<tr>
					<td><label for="Gender">Gender</label></td>
					<td><select id="Gender" name="Gender" required>
							<option value="Male">Male</option>
							<option value="Female">Female</option>
							<option value="Other">Other</option>
					</select></td>
				</tr>

				<tr>
					<td><label for="Symptom">Symptoms</label></td>
					<td><input type="text" id="Symptom" name="Symptom"
						placeholder="Describe symptoms" /></td>
				</tr>

				<tr>
					<td><label for="Time">Time</label></td>
					<td><input type="time" id="Time" name="Time" required /></td>
				</tr>

				<tr>
					<td colspan="2" style="text-align: center;">
						<button type="submit">Make an Appointment</button>
					</td>
				</tr>

			</table>
		</form>
	</div>

</body>
</html>
