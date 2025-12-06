package utils;

import com.opencsv.CSVReader;
import DTO.ContactoDTO;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class LeerCSV {

    public static List<ContactoDTO> loadActorsFromCsv(String path) {
        List<ContactoDTO> contactoDTOs = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {
            String[] row;

            // Saltar cabecera si la hay
            reader.readNext();

            while ((row = reader.readNext()) != null) {
                String nombre = "";
                if (row.length >= 2) {
                    nombre = row[0].trim() + " " + row[1].trim(); // Unir firstname + lastname
                } else if (row.length == 1) {
                    nombre = row[0].trim();
                }

                String telefono = ""; // vacío por defecto
                String email = "";    // vacío por defecto

                ContactoDTO contacto = new ContactoDTO(nombre, telefono, email);
                contactoDTOs.add(contacto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return contactoDTOs;
    }
}
