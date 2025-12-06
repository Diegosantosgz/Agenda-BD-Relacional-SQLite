package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import DTO.ContactoDTO;


public class ContactoDAO {


    private Connection conexion;

    public ContactoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    // Crear contacto
    public void insertarContacto(ContactoDTO contacto) throws SQLException {
        String sql = "INSERT INTO Contacto (Nombre, Telefono, Email) VALUES (?, ?, ?)";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, contacto.getNombre());
        ps.setString(2, contacto.getTelefono());
        ps.setString(3, contacto.getEmail());
        ps.executeUpdate();
    }

    // Listar contactos
    public ArrayList<ContactoDTO> listarContactos() throws SQLException {
        ArrayList<ContactoDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM Contacto";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            ContactoDTO c = new ContactoDTO(
                    rs.getInt("ID_Contacto"),
                    rs.getString("Nombre"),
                    rs.getString("Telefono"),
                    rs.getString("Email")
            );
            lista.add(c);
        }

        return lista;
    }

    // Buscar contacto (busca en nombre, telefono o email)
    public ArrayList<ContactoDTO> buscarContactos(String texto) throws SQLException {
        ArrayList<ContactoDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM Contacto WHERE Nombre LIKE ? OR Telefono LIKE ? OR Email LIKE ?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        String busqueda = "%" + texto + "%";

        ps.setString(1, busqueda);
        ps.setString(2, busqueda);
        ps.setString(3, busqueda);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(new ContactoDTO(
                    rs.getInt("ID_Contacto"),
                    rs.getString("Nombre"),
                    rs.getString("Telefono"),
                    rs.getString("Email")
            ));
        }

        return lista;
    }

    // Modificar contacto
    public void modificarContacto(ContactoDTO contacto) throws SQLException {
        String sql = "UPDATE Contacto SET Nombre = ?, Telefono = ?, Email = ? WHERE ID_Contacto = ?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, contacto.getNombre());
        ps.setString(2, contacto.getTelefono());
        ps.setString(3, contacto.getEmail());
        ps.setInt(4, contacto.getId());

        ps.executeUpdate();
    }

    // Eliminar contacto por ID
    public void eliminarContacto(int id) throws SQLException {
        String sql = "DELETE FROM Contacto WHERE ID_Contacto = ?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    // Ver grupos a los que pertenece un contacto
    public ArrayList<String> verGruposDeContacto(int idContacto) throws SQLException {
        ArrayList<String> grupos = new ArrayList<>();

        String sql = "SELECT g.Nombre_Grupo FROM Grupo g " +
                     "INNER JOIN Contacto_Grupo cg ON g.ID_Grupo = cg.Grupo_ID " +
                     "WHERE cg.Contacto_ID = ?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idContacto);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            grupos.add(rs.getString("Nombre_Grupo"));
        }

        return grupos;
    }
}
