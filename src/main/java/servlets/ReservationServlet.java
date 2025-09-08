/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlets;

/**
 *
 * @author yonathanancheogonzalez
 */
import models.Reservation;
import models.User;
import utils.DatabaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/reservations")
public class ReservationServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect("login");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("edit".equals(action)) {
            editReservation(request, response, user);
        } else if ("delete".equals(action)) {
            deleteReservation(request, response, user);
        } else {
            listReservations(request, response, user);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect("login");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("update".equals(action)) {
            updateReservation(request, response, user);
        } else {
            createReservation(request, response, user);
        }
    }
    
    private void listReservations(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        
        List<Reservation> reservations = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM reservations WHERE user_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setLong(1, user.getId());
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Reservation reservation = new Reservation();
                reservation.setId(rs.getLong("id"));
                reservation.setHotelName(rs.getString("hotel_name"));
                reservation.setRoomType(rs.getString("room_type"));
                reservation.setCheckIn(rs.getDate("check_in").toLocalDate());
                reservation.setCheckOut(rs.getDate("check_out").toLocalDate());
                reservation.setGuests(rs.getInt("guests"));
                reservation.setUserId(rs.getLong("user_id"));
                reservations.add(reservation);
            }
            
        } catch (SQLException e) {
            request.setAttribute("error", "Error al cargar reservas");
        }
        
        request.setAttribute("reservations", reservations);
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
    
    private void createReservation(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        
        try {
            String hotelName = request.getParameter("hotelName");
            String roomType = request.getParameter("roomType");
            LocalDate checkIn = LocalDate.parse(request.getParameter("checkIn"));
            LocalDate checkOut = LocalDate.parse(request.getParameter("checkOut"));
            int guests = Integer.parseInt(request.getParameter("guests"));
            
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO reservations (hotel_name, room_type, check_in, check_out, guests, user_id) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, hotelName);
                stmt.setString(2, roomType);
                stmt.setDate(3, Date.valueOf(checkIn));
                stmt.setDate(4, Date.valueOf(checkOut));
                stmt.setInt(5, guests);
                stmt.setLong(6, user.getId());
                
                stmt.executeUpdate();
                request.setAttribute("success", "Reserva creada exitosamente");
                
            } catch (SQLException e) {
                request.setAttribute("error", "Error al crear reserva");
            }
            
        } catch (Exception e) {
            request.setAttribute("error", "Datos inválidos");
        }
        
        listReservations(request, response, user);
    }
    
    private void editReservation(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "SELECT * FROM reservations WHERE id = ? AND user_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setLong(1, id);
                stmt.setLong(2, user.getId());
                
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    Reservation reservation = new Reservation();
                    reservation.setId(rs.getLong("id"));
                    reservation.setHotelName(rs.getString("hotel_name"));
                    reservation.setRoomType(rs.getString("room_type"));
                    reservation.setCheckIn(rs.getDate("check_in").toLocalDate());
                    reservation.setCheckOut(rs.getDate("check_out").toLocalDate());
                    reservation.setGuests(rs.getInt("guests"));
                    reservation.setUserId(rs.getLong("user_id"));
                    
                    request.setAttribute("reservation", reservation);
                    request.getRequestDispatcher("reservation-form.jsp").forward(request, response);
                    return;
                }
                
            } catch (SQLException e) {
                request.setAttribute("error", "Error al cargar reserva");
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "ID inválido");
        }
        
        listReservations(request, response, user);
    }
    
    private void updateReservation(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String hotelName = request.getParameter("hotelName");
            String roomType = request.getParameter("roomType");
            LocalDate checkIn = LocalDate.parse(request.getParameter("checkIn"));
            LocalDate checkOut = LocalDate.parse(request.getParameter("checkOut"));
            int guests = Integer.parseInt(request.getParameter("guests"));
            
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "UPDATE reservations SET hotel_name = ?, room_type = ?, check_in = ?, check_out = ?, guests = ? WHERE id = ? AND user_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, hotelName);
                stmt.setString(2, roomType);
                stmt.setDate(3, Date.valueOf(checkIn));
                stmt.setDate(4, Date.valueOf(checkOut));
                stmt.setInt(5, guests);
                stmt.setLong(6, id);
                stmt.setLong(7, user.getId());
                
                int updated = stmt.executeUpdate();
                
                if (updated > 0) {
                    request.setAttribute("success", "Reserva actualizada exitosamente");
                } else {
                    request.setAttribute("error", "No se pudo actualizar la reserva");
                }
                
            } catch (SQLException e) {
                request.setAttribute("error", "Error al actualizar reserva");
            }
            
        } catch (Exception e) {
            request.setAttribute("error", "Datos inválidos");
        }
        
        listReservations(request, response, user);
    }
    
    private void deleteReservation(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "DELETE FROM reservations WHERE id = ? AND user_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setLong(1, id);
                stmt.setLong(2, user.getId());
                
                int deleted = stmt.executeUpdate();
                
                if (deleted > 0) {
                    request.setAttribute("success", "Reserva eliminada exitosamente");
                } else {
                    request.setAttribute("error", "No se pudo eliminar la reserva");
                }
                
            } catch (SQLException e) {
                request.setAttribute("error", "Error al eliminar reserva");
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "ID inválido");
        }
        
        listReservations(request, response, user);
    }
}
