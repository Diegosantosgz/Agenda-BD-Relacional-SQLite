package DAO;

import DTO.GrupoDTO;
import java.sql.*;
import java.util.ArrayList;

public class GrupoDAO {

    private Connection conexion;

    public GrupoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public void insertarGrupo(GrupoDTO grupo) throws SQLException {
        String sql = "INSERT INTO Grupo (Nombre_Grupo) VALUES (?)";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, grupo.getNombreGrupo());
        ps.executeUpdate();
    }

    public ArrayList<GrupoDTO> listarGrupos() throws SQLException {
        ArrayList<GrupoDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM Grupo";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(new GrupoDTO(
                    rs.getInt("ID_Grupo"),
                    rs.getString("Nombre_Grupo")
            ));
        }

        return lista;
    }

    public void modificarGrupo(GrupoDTO grupo) throws SQLException {
        String sql = "UPDATE Grupo SET Nombre_Grupo = ? WHERE ID_Grupo = ?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, grupo.getNombreGrupo());
        ps.setInt(2, grupo.getId());
        ps.executeUpdate();
    }

    public void eliminarGrupo(int id) throws SQLException {
        String sql = "DELETE FROM Grupo WHERE ID_Grupo = ?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    // Ver contactos dentro de un grupo
    public ArrayList<String> verContactosEnGrupo(int idGrupo) throws SQLException {
        ArrayList<String> contactos = new ArrayList<>();

        String sql = "SELECT c.Nombre FROM Contacto c " +
                     "INNER JOIN Contacto_Grupo cg ON c.ID_Contacto = cg.Contacto_ID " +
                     "WHERE cg.Grupo_ID = ?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idGrupo);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            contactos.add(rs.getString("Nombre"));
        }

        return contactos;
    }
}
