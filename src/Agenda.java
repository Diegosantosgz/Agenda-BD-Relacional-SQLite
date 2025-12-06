import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;


import DTO.ContactoDTO;
import DTO.GrupoDTO;
import Factory.ConnectionFactory;
import DAO.ContactoDAO;
import DAO.GrupoDAO;
import DAO.Contacto_GrupoDAO;
import utils.LeerCSV;

public class Agenda {

    // Scanner y DAO globales
    private static Scanner sc = new Scanner(System.in);
    private static ContactoDAO contactoDAO;
    private static GrupoDAO grupoDAO;
    private static Contacto_GrupoDAO contactoGrupoDAO;

    public static void main(String[] args) {

        try (Connection conn = ConnectionFactory.getConnection()) {

            // Inicializamos los DAOs
            contactoDAO = new ContactoDAO(conn);
            grupoDAO = new GrupoDAO(conn);
            contactoGrupoDAO = new Contacto_GrupoDAO(conn);

            String opcion;
           
            do {
                menu();
                opcion = dameOpcion();

                switch (opcion) {

                    case "1":
                        crearContacto();
                        break;
                    case "2":
                        listarContactos();
                        break;
                    case "3":
                        buscarContactos();
                        break;
                    case "4":
                        modificarContacto();
                        break;
                    case "5":
                        eliminarContacto();
                        break;
                    case "6":
                        verGruposDeContacto();
                        break;
                    case "7":
                        cargarCSV();
                        break;
                    case "8":
                        crearGrupo();
                        break;
                    case "9":
                        listarGrupos();
                        break;
                    case "10":
                        modificarGrupo();
                        break;
                    case "11":
                        eliminarGrupo();
                        break;
                    case "12":
                        verContactosDeGrupo();
                        break;
                    case "13":
                        anadirContactoAGrupo();
                        break;
                    case "0":
                        System.out.println("Aplicacion Finalizada");
                        break;
                    default:
                        System.out.println("Opción incorrecta.");
                }

            } while (!opcion.equals("0"));

        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        }
    }

       private static void menu() {
        System.out.println("\n===== AGENDA =====");
        System.out.println("1. Crear contacto");
        System.out.println("2. Listar contactos");
        System.out.println("3. Buscar contactos");
        System.out.println("4. Modificar contacto");
        System.out.println("5. Eliminar contacto");
        System.out.println("6. Ver grupos de un contacto");
        System.out.println("7. Cargar CSV de contactos");
        System.out.println("8. Crear grupo");
        System.out.println("9. Listar grupos");
        System.out.println("10. Modificar grupo");
        System.out.println("11. Eliminar grupo");
        System.out.println("12. Ver contactos de un grupo");
        System.out.println("13. Añadir contacto a un grupo");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    private static String dameOpcion() {
        return sc.nextLine();
    }

    // A partir de aqui, los contactos

    private static void crearContacto() {
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            if (!nombre.matches("[A-Za-z ]+")) {
                System.out.println("Nombre inválido. Solo letras y espacios permitidos.");
                return;
            }

            System.out.print("Teléfono (9 dígitos): ");
            String telefono = sc.nextLine();
            if (!telefono.matches("\\d{9}")) {
                System.out.println("Teléfono inválido. Debe tener 9 dígitos.");
                return;
            }

            System.out.print("Email: ");
            String email = sc.nextLine();
            if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
                System.out.println("Email inválido. Debe contener @ y .");
                return;
            }

            ContactoDTO c = new ContactoDTO(nombre, telefono, email);
            contactoDAO.insertarContacto(c);
            System.out.println("Contacto creado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al crear contacto: " + e.getMessage());
        }
    }

    private static void listarContactos() {
        try {
            List<ContactoDTO> lista = contactoDAO.listarContactos();
            System.out.println("\n--- Contactos ---");
            for (ContactoDTO c : lista) System.out.println(c);
        } catch (SQLException e) {
            System.out.println("Error al listar contactos: " + e.getMessage());
        }
    }

    private static void buscarContactos() {
        try {
            System.out.print("Buscar: ");
            String texto = sc.nextLine();
            List<ContactoDTO> lista = contactoDAO.buscarContactos(texto);
            System.out.println("\n--- Resultados ---");
            for (ContactoDTO c : lista) System.out.println(c);
        } catch (SQLException e) {
            System.out.println("Error al buscar contactos: " + e.getMessage());
        }
    }

   // Método para modificar los datos de un contacto existente
private static void modificarContacto() {
    try {
        // Pedimos el ID del contacto a modificar
        System.out.print("ID del contacto a modificar: ");
        int id = Integer.parseInt(sc.nextLine());

        // Obtenemos todos los contactos de la base de datos
        List<ContactoDTO> lista = contactoDAO.listarContactos();

        // Buscamos el contacto que coincide con el ID introducido
        ContactoDTO contacto = null;
        for (ContactoDTO c : lista) {
            if (c.getId() == id) {
                contacto = c;
            }
        }

        // Si no se encuentra el contacto, mostramos mensaje y salimos del método
        if (contacto == null) {
            System.out.println("No existe ese contacto.");
            return;
        }


            System.out.print("Nuevo nombre (" + contacto.getNombre() + "): ");
            String nombre = sc.nextLine();
            if (!nombre.isEmpty() && !nombre.matches("[A-Za-z ]+")) {
                System.out.println("Nombre inválido. Solo letras y espacios permitidos.");
                return;
            }

            System.out.print("Nuevo teléfono (" + contacto.getTelefono() + "): ");
            String telefono = sc.nextLine();
            if (!telefono.isEmpty() && !telefono.matches("\\d{9}")) {
                System.out.println("Teléfono inválido. Debe tener 9 dígitos.");
                return;
            }

            System.out.print("Nuevo email (" + contacto.getEmail() + "): ");
            String email = sc.nextLine();
            if (!email.isEmpty() && !email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
                System.out.println("Email inválido. Debe contener @ y .");
                return;
            }

            if (!nombre.isEmpty()) contacto.setNombre(nombre);
            if (!telefono.isEmpty()) contacto.setTelefono(telefono);
            if (!email.isEmpty()) contacto.setEmail(email);

            contactoDAO.modificarContacto(contacto);
            System.out.println("Contacto actualizado.");

        } catch (SQLException e) {
            System.out.println("Error al modificar contacto: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    private static void eliminarContacto() {
        try {
            System.out.print("ID del contacto a eliminar: ");
            int id = Integer.parseInt(sc.nextLine());
            contactoDAO.eliminarContacto(id);
            System.out.println("Contacto eliminado.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar contacto: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    private static void verGruposDeContacto() {
        try {
            System.out.print("ID del contacto: ");
            int id = Integer.parseInt(sc.nextLine());
            List<String> grupos = contactoDAO.verGruposDeContacto(id);
            System.out.println("\n--- Grupos del contacto ---");
            for (String g : grupos) System.out.println(g);
        } catch (SQLException e) {
            System.out.println("Error al ver grupos: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    private static void cargarCSV() {
        System.out.print("Ruta del CSV: ");
        String ruta = sc.nextLine();
        List<ContactoDTO> contactos = LeerCSV.loadActorsFromCsv(ruta);

        for (ContactoDTO c : contactos) {
            try {
                contactoDAO.insertarContacto(c);
            } catch (SQLException e) {
                System.out.println("Error al insertar contacto: " + c.getNombre());
            }
        }
        System.out.println("CSV cargado correctamente.");
    }

    // A partir de aqui, los grupos

    private static void crearGrupo() {
        try {
            System.out.print("Nombre del grupo: ");
            String nombre = sc.nextLine();
            GrupoDTO grupo = new GrupoDTO(nombre);
            grupoDAO.insertarGrupo(grupo);
            System.out.println("Grupo creado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al crear grupo: " + e.getMessage());
        }
    }

    private static void listarGrupos() {
        try {
            List<GrupoDTO> lista = grupoDAO.listarGrupos();
            System.out.println("\n--- Grupos ---");
            for (GrupoDTO g : lista) System.out.println(g);
        } catch (SQLException e) {
            System.out.println("Error al listar grupos: " + e.getMessage());
        }
    }

    private static void modificarGrupo() {
        try {
            System.out.print("ID del grupo a modificar: ");
            int id = Integer.parseInt(sc.nextLine());

            List<GrupoDTO> lista = grupoDAO.listarGrupos();
            GrupoDTO grupo = null;
            for (GrupoDTO g : lista) if (g.getId() == id) grupo = g;
            if (grupo == null) {
                System.out.println("No existe ese grupo.");
                return;
            }

            System.out.print("Nuevo nombre (" + grupo.getNombreGrupo() + "): ");
            String nombre = sc.nextLine();
            if (!nombre.isEmpty()) grupo.setNombreGrupo(nombre);

            grupoDAO.modificarGrupo(grupo);
            System.out.println("Grupo actualizado.");
        } catch (SQLException e) {
            System.out.println("Error al modificar grupo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    private static void eliminarGrupo() {
        try {
            System.out.print("ID del grupo a eliminar: ");
            int id = Integer.parseInt(sc.nextLine());
            grupoDAO.eliminarGrupo(id);
            System.out.println("Grupo eliminado.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar grupo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    private static void verContactosDeGrupo() {
        try {
            System.out.print("ID del grupo: ");
            int id = Integer.parseInt(sc.nextLine());
            List<String> contactos = grupoDAO.verContactosEnGrupo(id);
            System.out.println("\n--- Contactos del grupo ---");
            for (String c : contactos) System.out.println(c);
        } catch (SQLException e) {
            System.out.println("Error al ver contactos: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    private static void anadirContactoAGrupo() {
        try {
            System.out.print("ID del contacto: ");
            int idContacto = Integer.parseInt(sc.nextLine());
            System.out.print("ID del grupo: ");
            int idGrupo = Integer.parseInt(sc.nextLine());
            contactoGrupoDAO.agregarContactoAGrupo(idContacto, idGrupo);
            System.out.println("Contacto añadido al grupo.");
        } catch (SQLException e) {
            System.out.println("Error al añadir contacto al grupo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }
}
