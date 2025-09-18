package java8streams;

import static BL.Metodos.*;
import ML.Persona;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Java8Streams {

    public static void main(String[] args) {

        try (BufferedReader reader = new BufferedReader(new FileReader("Prueba.txt"))) {
            String texto = reader.readLine();//Lee Linea
            if (texto != null) {

                List<Persona> personas = Arrays.stream(texto.split("\\+"))
                        .map(data -> {
                            String[] partes = data.split("-");
                            String nombre = capitalize(partes[0]);
                            String correo = partes[1];
                            LocalDate fechaNacimiento = LocalDate.parse(partes[2], DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                            String apellido = capitalize(partes[3]);
                            char sexo = partes[4].charAt(0);

                            int edad = LocalDate.now().getYear() - fechaNacimiento.getYear();
                            if (LocalDate.now().getDayOfYear() < fechaNacimiento.getDayOfYear()) {
                                edad--;
                            }

                            String id = nombre.substring(0, 2).toLowerCase() + edad + sexo + digitosA();

                            String correoCompleto = nombre.toLowerCase() + "." + edad + "." + id + "@" + correo.toLowerCase() + ".com";

                            return new Persona(nombre, apellido, correoCompleto, fechaNacimiento, id, sexo);
                        })
                        .collect(Collectors.toList());

                personas.forEach(System.out::println);

                // Ejercicio 2
                obtenerDatosAdicionales(personas);


            } else {
                System.out.println("El archivo está vacío.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
