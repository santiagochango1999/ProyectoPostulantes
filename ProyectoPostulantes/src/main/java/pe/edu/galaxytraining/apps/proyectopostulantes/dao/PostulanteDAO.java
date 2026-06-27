/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.galaxytraining.apps.proyectopostulantes.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import pe.edu.galaxytraining.apps.proyectopostulantes.model.Postulante;
import pe.edu.galaxytraining.apps.proyectopostulantes.model.Ubigeo;
import pe.edu.galaxytraining.apps.proyectopostulantes.util.BDConexion;

/**
 *
 * @author Det-Pc
 */
public class PostulanteDAO {
   // =========================
    // LISTAR TODOS
    // =========================
    public List<Postulante> listar() {

        List<Postulante> lista = new ArrayList<>();

        String sql = """
            SELECT p.id_postulante,
                   p.nombres,
                   p.apellido_paterno,
                   p.apellido_materno,
                   p.dni,
                   p.fecha_nacimiento,
                   p.telefono_fijo,
                   p.celular,
                   p.correo,
                   p.sexo,
                   p.direccion,
                   u.codigo_ubigeo,
                   u.departamento,
                   u.provincia,
                   u.distrito
            FROM postulante p
            LEFT JOIN ubigeo u ON p.codigo_ubigeo = u.codigo_ubigeo
        """;

        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Postulante p = new Postulante();

                p.setIdPostulante(rs.getInt("id_postulante"));
                p.setNombres(rs.getString("nombres"));
                p.setApellidoPaterno(rs.getString("apellido_paterno"));
                p.setApellidoMaterno(rs.getString("apellido_materno"));
                p.setDni(rs.getString("dni"));
                p.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
                p.setTelefonoFijo(rs.getString("telefono_fijo"));
                p.setCelular(rs.getString("celular"));
                p.setCorreo(rs.getString("correo"));
                p.setSexo(rs.getString("sexo"));
                p.setDireccion(rs.getString("direccion"));

                Ubigeo u = new Ubigeo();
                u.setCodigoUbigeo(rs.getString("codigo_ubigeo"));
                u.setDepartamento(rs.getString("departamento"));
                u.setProvincia(rs.getString("provincia"));
                u.setDistrito(rs.getString("distrito"));

                p.setUbigeo(u);

                lista.add(p);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error al listar postulantes: " + e.getMessage());
        }

        return lista;
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    public Postulante buscarPorId(int id) {

        Postulante p = null;

        String sql = """
            SELECT *
            FROM postulante p
            LEFT JOIN ubigeo u ON p.codigo_ubigeo = u.codigo_ubigeo
            WHERE p.id_postulante = ?
        """;

        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                p = new Postulante();

                p.setIdPostulante(rs.getInt("id_postulante"));
                p.setNombres(rs.getString("nombres"));
                p.setApellidoPaterno(rs.getString("apellido_paterno"));
                p.setApellidoMaterno(rs.getString("apellido_materno"));
                p.setDni(rs.getString("dni"));
                p.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
                p.setTelefonoFijo(rs.getString("telefono_fijo"));
                p.setCelular(rs.getString("celular"));
                p.setCorreo(rs.getString("correo"));
                p.setSexo(rs.getString("sexo"));
                p.setDireccion(rs.getString("direccion"));

                Ubigeo u = new Ubigeo();
                u.setCodigoUbigeo(rs.getString("codigo_ubigeo"));
                u.setDepartamento(rs.getString("departamento"));
                u.setProvincia(rs.getString("provincia"));
                u.setDistrito(rs.getString("distrito"));

                p.setUbigeo(u);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar postulante: " + e.getMessage());
        }

        return p;
    }

    // =========================
    // INSERTAR
    // =========================
    public void insertar(Postulante p) {

        String sql = """
            INSERT INTO postulante
            (nombres, apellido_paterno, apellido_materno,
             dni, fecha_nacimiento,
             telefono_fijo, celular,
             correo, sexo, codigo_ubigeo)
            VALUES (?,?,?,?,?,?,?,?,?,?)
        """;

        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, p.getNombres());
            ps.setString(2, p.getApellidoPaterno());
            ps.setString(3, p.getApellidoMaterno());
            ps.setString(4, p.getDni());
            ps.setDate(5, java.sql.Date.valueOf(p.getFechaNacimiento()));
            ps.setString(6, p.getTelefonoFijo());
            ps.setString(7, p.getCelular());
            ps.setString(8, p.getCorreo());
            ps.setString(9, p.getSexo());
            ps.setString(10, p.getUbigeo().getCodigoUbigeo());

            ps.executeUpdate();

            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error al insertar postulante: " + e.getMessage());
        }
    }

    // =========================
    // ACTUALIZAR
    // =========================
    public void actualizar(Postulante p) {

        String sql = """
            UPDATE postulante
            SET nombres = ?,
            apellido_paterno = ?,
            apellido_materno = ?,
            dni = ?,
            fecha_nacimiento = ?,
            telefono_fijo = ?,
            celular = ?,
            correo = ?,
            sexo = ?,
            direccion = ?,
            codigo_ubigeo = ?
            WHERE id_postulante = ?
            """;

        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, p.getNombres());
            ps.setString(2, p.getApellidoPaterno());
            ps.setString(3, p.getApellidoMaterno());
            ps.setString(4, p.getDni());

            ps.setDate(5, java.sql.Date.valueOf(p.getFechaNacimiento()));

            ps.setString(6, p.getTelefonoFijo());
            ps.setString(7, p.getCelular());
            ps.setString(8, p.getCorreo());
            ps.setString(9, p.getSexo());
            ps.setString(10, p.getDireccion());
            ps.setString(11, p.getUbigeo().getCodigoUbigeo());

            ps.setInt(12, p.getIdPostulante());

            ps.executeUpdate();

            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar postulante: " + e.getMessage());
        }
    }

    // =========================
    // ELIMINAR
    // =========================
    public void eliminar(int id) {

        String sql = "DELETE FROM postulante WHERE id = ?";

        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar postulante: " + e.getMessage());
        }
    }
    
    // =========================
    // BUSCAR POR DNI
    // =========================
    
    public Postulante buscarPorDni(String dni) {

        Postulante postulante = null;
        String sql = """
            SELECT id_postulante,
                   nombres,
                   apellido_paterno,
                   apellido_materno,
                   dni
            FROM postulante
            WHERE dni = ?
            """;
        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                postulante = new Postulante();
                postulante.setIdPostulante(rs.getInt("id_postulante"));
                postulante.setNombres(rs.getString("nombres"));
                postulante.setApellidoPaterno(rs.getString("apellido_paterno"));
                postulante.setApellidoMaterno(rs.getString("apellido_materno"));
                postulante.setDni(rs.getString("dni"));
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error al buscar DNI: " + e.getMessage());
        }
        return postulante;
    }
    // =========================
    // BUSCAR POR CORREO
    // =========================
    
    public Postulante buscarPorCorreo(String correo) {

        Postulante postulante = null;
        String sql = """
            SELECT id_postulante,
                   nombres,
                   apellido_paterno,
                   apellido_materno,
                   correo
            FROM postulante
            WHERE correo = ?
            """;

        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                postulante = new Postulante();
                postulante.setIdPostulante(rs.getInt("id_postulante"));
                postulante.setNombres(rs.getString("nombres"));
                postulante.setApellidoPaterno(rs.getString("apellido_paterno"));
                postulante.setApellidoMaterno(rs.getString("apellido_materno"));
                postulante.setCorreo(rs.getString("correo"));
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar correo: "+ e.getMessage());
        }

        return postulante;
    }
    
    
    // =========================
    // BUCAR GENERAL
    // =========================
    
    public List<Postulante> buscarGeneral(String texto) {

        List<Postulante> lista = new ArrayList<>();

        String sql = """
            SELECT p.id_postulante,
                   p.nombres,
                   p.apellido_paterno,
                   p.apellido_materno,
                   p.dni,
                   p.fecha_nacimiento,
                   p.telefono_fijo,
                   p.celular,
                   p.correo,
                   p.sexo,
                   p.direccion,
                   p.codigo_ubigeo,
                   u.departamento,
                   u.provincia,
                   u.distrito
            FROM postulante p
            LEFT JOIN ubigeo u ON p.codigo_ubigeo = u.codigo_ubigeo
            WHERE p.nombres LIKE ?
               OR p.apellido_paterno LIKE ?
               OR p.apellido_materno LIKE ?
        """;

        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            String param = "%" + texto + "%";

            for (int i = 1; i <= 3; i++) {
                ps.setString(i, param);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Postulante p = new Postulante();

                p.setIdPostulante(rs.getInt("id_postulante"));
                p.setNombres(rs.getString("nombres"));
                p.setApellidoPaterno(rs.getString("apellido_paterno"));
                p.setApellidoMaterno(rs.getString("apellido_materno"));
                p.setDni(rs.getString("dni"));
                java.sql.Date fecha = rs.getDate("fecha_nacimiento");
                if(fecha != null){
                    p.setFechaNacimiento(fecha.toLocalDate());
                }
                p.setTelefonoFijo(rs.getString("telefono_fijo"));
                p.setCelular(rs.getString("celular"));
                p.setCorreo(rs.getString("correo"));
                p.setSexo(rs.getString("sexo"));
                p.setDireccion(rs.getString("direccion"));

                Ubigeo u = new Ubigeo();
                u.setCodigoUbigeo(rs.getString("codigo_ubigeo"));
                u.setDepartamento(rs.getString("departamento"));
                u.setProvincia(rs.getString("provincia"));
                u.setDistrito(rs.getString("distrito"));

                p.setUbigeo(u);

                lista.add(p);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error en búsqueda general: " + e.getMessage());
        }

        return lista;
    }
    
    /*public List<Postulante> buscarGeneral(String texto) {

        List<Postulante> lista = new ArrayList<>();

        String sql = """
            SELECT p.id_postulante,
                   p.nombres,
                   p.apellido_paterno,
                   p.apellido_materno,
                   p.dni,
                   p.fecha_nacimiento,
                   p.telefono_fijo,
                   p.celular,
                   p.correo,
                   p.sexo,
                   p.direccion,
                   p.codigo_ubigeo,
                   u.departamento,
                   u.provincia,
                   u.distrito
            FROM postulante p
            LEFT JOIN ubigeo u ON p.codigo_ubigeo = u.codigo_ubigeo
            WHERE p.nombres LIKE ?
               OR p.apellido_paterno LIKE ?
               OR p.apellido_materno LIKE ?
               OR p.dni LIKE ?
               OR p.correo LIKE ?
               OR p.celular LIKE ?
               OR p.telefono_fijo LIKE ?
               OR u.departamento LIKE ?
               OR u.provincia LIKE ?
               OR u.distrito LIKE ?
        """;

        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            String param = "%" + texto + "%";

            for (int i = 1; i <= 10; i++) {
                ps.setString(i, param);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Postulante p = new Postulante();

                p.setIdPostulante(rs.getInt("id_postulante"));
                p.setNombres(rs.getString("nombres"));
                p.setApellidoPaterno(rs.getString("apellido_paterno"));
                p.setApellidoMaterno(rs.getString("apellido_materno"));
                p.setDni(rs.getString("dni"));
                java.sql.Date fecha = rs.getDate("fecha_nacimiento");
                if(fecha != null){
                    p.setFechaNacimiento(fecha.toLocalDate());
                }
                p.setTelefonoFijo(rs.getString("telefono_fijo"));
                p.setCelular(rs.getString("celular"));
                p.setCorreo(rs.getString("correo"));
                p.setSexo(rs.getString("sexo"));
                p.setDireccion(rs.getString("direccion"));

                Ubigeo u = new Ubigeo();
                u.setCodigoUbigeo(rs.getString("codigo_ubigeo"));
                u.setDepartamento(rs.getString("departamento"));
                u.setProvincia(rs.getString("provincia"));
                u.setDistrito(rs.getString("distrito"));

                p.setUbigeo(u);

                lista.add(p);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error en búsqueda general: " + e.getMessage());
        }

        return lista;
    }*/
}