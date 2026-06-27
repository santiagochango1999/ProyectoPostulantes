
package pe.edu.galaxytraining.apps.proyectopostulantes.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pe.edu.galaxytraining.apps.proyectopostulantes.util.BDConexion;
import pe.edu.galaxytraining.apps.proyectopostulantes.model.Ubigeo;

/**
 *
 * @author Det-Pc
 */
public class UbigeoDAO {
    
    public List<String> listarDepartamentos(){
        Connection conn = BDConexion.getConnection();
        List<String> departamentos= new ArrayList<>();
        String sql = "SELECT DISTINCT departamento FROM ubigeo ORDER BY departamento ";
        try {
            PreparedStatement ps= conn.prepareStatement(sql);
            ResultSet rs =ps.executeQuery();
             while (rs.next()) {

                departamentos.add(rs.getString("departamento"));

            }
            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
             System.out.println("Error al listar departamentos: "
                    + e.getMessage());
        }
        return departamentos;
    }
    
    public List<String> listarProvincias(String departamento){
        Connection conn = BDConexion.getConnection();
        List<String> provincias= new ArrayList<>();
        String sql = """
                 SELECT DISTINCT provincia
                 FROM ubigeo
                 WHERE departamento = ?
                 ORDER BY provincia
                 """;
        try {
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1, departamento);
            ResultSet rs= ps.executeQuery();
             while (rs.next()) {

            provincias.add(rs.getString("provincia"));

            }

            rs.close();
            ps.close();
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("Error al listar provincias: "
                + e.getMessage());
        }
         return provincias;
    }
    
    public List<Ubigeo> listarDistritos(String departamento, String provincia) {
    Connection conn = BDConexion.getConnection();
    List<Ubigeo> distritos = new ArrayList<>();
    String sql = """
                 SELECT codigo_ubigeo,
                        departamento,
                        provincia,
                        distrito
                 FROM ubigeo
                 WHERE departamento = ?
                 AND provincia = ?
                 ORDER BY distrito
                 """;
    try {

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, departamento);
        ps.setString(2, provincia);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Ubigeo ubigeo = new Ubigeo();

            ubigeo.setCodigoUbigeo(
                    rs.getString("codigo_ubigeo"));

            ubigeo.setDepartamento(
                    rs.getString("departamento"));

            ubigeo.setProvincia(
                    rs.getString("provincia"));

            ubigeo.setDistrito(
                    rs.getString("distrito"));

            distritos.add(ubigeo);

        }

        rs.close();
        ps.close();
        conn.close();

    } catch (SQLException e) {
        System.out.println("Error al listar distritos: "+ e.getMessage());

    }
    return distritos;
    }
    
    public List<Ubigeo> buscarUbigeo(String texto) {
        List<Ubigeo> lista = new ArrayList<>();
        String sql = """
            SELECT codigo_ubigeo,
                   departamento,
                   provincia,
                   distrito
            FROM ubigeo
            WHERE codigo_ubigeo LIKE ?
               OR distrito LIKE ?
            ORDER BY departamento,
                     provincia,
                     distrito
            """;
        try {
            Connection conn = BDConexion.getConnection();
            PreparedStatement ps =conn.prepareStatement(sql);
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Ubigeo u = new Ubigeo();
                u.setCodigoUbigeo(rs.getString("codigo_ubigeo"));
                u.setDepartamento(rs.getString("departamento"));
                u.setProvincia(rs.getString("provincia"));
                u.setDistrito(rs.getString("distrito"));
                lista.add(u);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar ubigeo: "+ e.getMessage());

        }

        return lista;
    }
    
}
