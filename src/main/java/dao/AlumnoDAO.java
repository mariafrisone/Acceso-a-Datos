package dao;

import database.DataBaseConnection;
import model.Alumnos;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {

    public void insertarAlumno (Alumnos alumno){

        String sql = "INSERT INTO alumnos (id_alumno, nombre, apellido, email, telefono) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conexion = DataBaseConnection.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, alumno.getId());
            ps.setString(2, alumno.getNombre());
            ps.setString(3, alumno.getApellido());
            ps.setString(4, alumno.getEmail());
            ps.setString(5, alumno.getTelefono());

            ps.executeUpdate();
            ps.close();

            System.out.println("Alumno introducido con éxito");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    public List <Alumnos> consultarAlumnos (){
        List<Alumnos> alumnos = new ArrayList<>();
        String sql = "SELECT * FROM alumnos";

        try {
            Connection conexion = DataBaseConnection.conectar();
            Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()){
                Alumnos alumno = new Alumnos(
                        rs.getInt("id_alumno"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email"),
                        rs.getString("telefono")
                );

                alumnos.add(alumno);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar el alumno: " + e.getMessage());;
        }
        return alumnos;
    }

    public void actualizarAlumno (int id, String nombre, String apellido, String email, String telefono){

        String sql = "UPDATE alumnos SET nombre = ?, apellido = ?, email = ?, telefono = ?, WHERE id_alumno = ?";
        try {
            Connection conexion = DataBaseConnection.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, email);
            ps.setString(4, telefono);
            ps.setInt(5, id);

            ps.executeUpdate();

            System.out.println("Alumno actualizado con éxito");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void eliminarAlumno (int id){

        String sql = "DELETE FROM alumnos WHERE id_alumno = ?";
        try {
            Connection conexion = DataBaseConnection.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Alumno eliminado con éxito");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void exportarArchivo(String rutaArchivo){

        String sql = "SELECT id_alumno, nombre, apellido, email, telefono FROM alumnos";
        try {
            Connection conexion = DataBaseConnection.conectar();
            Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            PrintWriter pw = new PrintWriter(new File(rutaArchivo));

            pw.println("id, nombre, apellido, email, telefono");

                while (rs.next()){
                    pw.println (
                            rs.getInt("id_alumno") +","+
                            rs.getString("nombre") +","+
                            rs.getString("apellido") + "," +
                            rs.getString("email") + "," +
                            rs.getString("telefono"));
            }
            System.out.println("Datos exportados con éxito a " + rutaArchivo);

        } catch (SQLException | FileNotFoundException e) {
            System.out.println("Error al exportar los datos: " + e.getMessage());;
        }
    }
}

