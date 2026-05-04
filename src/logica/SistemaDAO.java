/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import base_de_datos.Conexion;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class SistemaDAO {

    // Registro de Estudiantes
    public void altaEstudiante(String nombre, String matricula, int idCarrera) {
        String sql = "INSERT INTO estudiantes (nombre, matricula, carrera_id) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, matricula);
            ps.setInt(3, idCarrera);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Eliminación de Estudiantes
    public void eliminarEstudiante(String matricula) {
        String sql = "DELETE FROM estudiantes WHERE matricula = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, matricula);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Registro de Materias
    public void registrarMateria(String nombre) {
        String sql = "INSERT INTO materias (nombre) VALUES (?)";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Asignación de Calificaciones (REPLACE evita duplicados)
    public void asignarCalificacion(int idEst, int idMat, double calif) {
        // REPLACE funciona como un UPDATE automático si el ID de alumno y materia ya existen
        String sql = "REPLACE INTO calificaciones (estudiante_id, materia_id, calificacion) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idEst);
            ps.setInt(2, idMat);
            ps.setDouble(3, calif);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Datos para la tabla de la izquierda (Alumnos)
    public DefaultTableModel consultarAlumnosTabular() {
        String[] columnas = {"ID", "Nombre", "Matrícula", "Carrera"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        String sql = "SELECT e.id, e.nombre, e.matricula, c.nombre AS carrera FROM estudiantes e JOIN carreras c ON e.carrera_id = c.id";
        try (Connection con = Conexion.getConexion(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("id"), rs.getString("nombre"), rs.getString("matricula"), rs.getString("carrera")});
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return modelo;
    }

    // Datos para la tabla de la derecha (Notas específicas)
    public DefaultTableModel consultarCalificacionesPorAlumno(int idEstudiante) {
        String[] columnas = {"Materia", "Calificación"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        String sql = "SELECT m.nombre, c.calificacion FROM calificaciones c JOIN materias m ON c.materia_id = m.id WHERE c.estudiante_id = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getString("nombre"), rs.getDouble("calificacion")});
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return modelo;
    }
}