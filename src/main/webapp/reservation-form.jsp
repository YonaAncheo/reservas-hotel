<%-- 
    Document   : reservation-form
    Created on : 8 sep. 2025, 06:51:49
    Author     : yonathanancheogonzalez
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Editar Reserva</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
    <div class="container">
        <h1>Editar Reserva</h1>
        
        <form method="post" action="reservations">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="${reservation.id}">
            
            <div class="form-group">
                <label for="hotelName">Hotel:</label>
                <select id="hotelName" name="hotelName" required>
                    <option value="Hotel Plaza" ${reservation.hotelName == 'Hotel Plaza' ? 'selected' : ''}>Hotel Plaza</option>
                    <option value="Grand Hotel" ${reservation.hotelName == 'Grand Hotel' ? 'selected' : ''}>Grand Hotel</option>
                    <option value="Beach Resort" ${reservation.hotelName == 'Beach Resort' ? 'selected' : ''}>Beach Resort</option>
                    <option value="Mountain Lodge" ${reservation.hotelName == 'Mountain Lodge' ? 'selected' : ''}>Mountain Lodge</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="roomType">Tipo de Habitación:</label>
                <select id="roomType" name="roomType" required>
                    <option value="Simple" ${reservation.roomType == 'Simple' ? 'selected' : ''}>Simple</option>
                    <option value="Doble" ${reservation.roomType == 'Doble' ? 'selected' : ''}>Doble</option>
                    <option value="Suite" ${reservation.roomType == 'Suite' ? 'selected' : ''}>Suite</option>
                    <option value="Familiar" ${reservation.roomType == 'Familiar' ? 'selected' : ''}>Familiar</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="checkIn">Check-in:</label>
                <input type="date" id="checkIn" name="checkIn" value="${reservation.checkIn}" required>
            </div>
            
            <div class="form-group">
                <label for="checkOut">Check-out:</label>
                <input type="date" id="checkOut" name="checkOut" value="${reservation.checkOut}" required>
            </div>
            
            <div class="form-group">
                <label for="guests">Huéspedes:</label>
                <input type="number" id="guests" name="guests" min="1" max="10" value="${reservation.guests}" required>
            </div>
            
            <div class="actions">
                <button type="submit" class="btn">Actualizar Reserva</button>
                <a href="reservations" class="btn btn-secondary">Cancelar</a>
            </div>
        </form>
    </div>
</body>
</html>
