package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Contacto_GrupoDAO {

    private Connection conexion;

    public Contacto_GrupoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    // Añadir un contacto a un grupo
    public void agregarContactoAGrupo(int idContacto, int idGrupo) throws SQLException {
        String sql = "INSERT INTO Contacto_Grupo (Contacto_ID, Grupo_ID) VALUES (?, ?)";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idContacto);
        ps.setInt(2, idGrupo);
        ps.executeUpdate();
    }
}
