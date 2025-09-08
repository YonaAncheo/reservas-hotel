<%-- 
    Document   : dashboard
    Created on : 8 sep. 2025, 06:51:36
    Author     : yonathanancheogonzalez
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Hotel Reservations - Dashboard</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Reservas de Hotel</h1>
            <div class="user-info">
                Bienvenido, ${user.username} | <a href="login">Cerrar Sesión</a>
            </div>
            <div style="clear: both;"></div>
        </div>
        
        <div class="content">
            <h2>Nueva Reserva</h2>
            
            <c:if test="${not empty success}">
                <div class="alert alert-success">${success}</div>
            </c:if>
            
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            
            <form method="post" action="reservations">
                <div class="form-row">
                    <div class="form-group">
                        <label for="hotelName">Hotel:</label>
                        <select id="hotelName" name="hotelName" required>
                            <option value="">Seleccionar hotel</option>
                            <option value="Hotel Plaza">Hotel Plaza</option>
                            <option value="Grand Hotel">Grand Hotel</option>
                            <option value="Beach Resort">Beach Resort</option>
                            <option value="Mountain Lodge">Mountain Lodge</option>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="roomType">Tipo de Habitación:</label>
                        <select id="roomType" name="roomType" required>
                            <option value="">Seleccionar tipo</option>
                            <option value="Simple">Simple</option>
                            <option value="Doble">Doble</option>
                            <option value="Suite">Suite</option>
                            <option value="Familiar">Familiar</option>
                        </select>
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="checkIn">Check-in:</label>
                        <input type="date" id="checkIn" name="checkIn" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="checkOut">Check-out:</label>
                        <input type="date" id="checkOut" name="checkOut" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="guests">Huéspedes:</label>
                        <input type="number" id="guests" name="guests" min="1" max="10" required>
                    </div>
                    
                    <div class="form-group">
                        <button type="submit" class="btn">Crear Reserva</button>
                    </div>
                </div>
            </form>
            
            <h2>Mis Reservas</h2>
            
            <c:choose>
                <c:when test="${not empty reservations}">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Hotel</th>
                                <th>Tipo de Habitación</th>
                                <th>Check-in</th>
                                <th>Check-out</th>
                                <th>Huéspedes</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${reservations}" var="reservation">
                                <tr>
                                    <td>${reservation.hotelName}</td>
                                    <td>${reservation.roomType}</td>
                                    <td><fmt:formatDate value="${reservation.checkIn}" pattern="dd/MM/yyyy" /></td>
                                    <td><fmt:formatDate value="${reservation.checkOut}" pattern="dd/MM/yyyy" /></td>
                                    <td>${reservation.guests}</td>
                                    <td class="actions">
                                        <a href="reservations?action=edit&id=${reservation.id}" class="btn btn-warning">Editar</a>
                                        <a href="reservations?action=delete&id=${reservation.id}" 
                                           onclick="return confirm('¿Estás seguro de eliminar esta reserva?')" 
                                           class="btn btn-danger">Eliminar</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <p>No tienes reservas actualmente.</p>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
