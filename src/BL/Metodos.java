package BL;

import ML.Persona;
import java.time.LocalDate;
import java.time.Period;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class Metodos {

    // Método para capitalizar la primera letra del nombre
    public static String capitalize(String nombre) {
        return nombre.substring(0, 1).toUpperCase() + nombre.substring(1).toLowerCase();
    }

    // Método para obtener 4 dígitos aleatorios
    public static String digitosA() {
        return String.format("%04d", ThreadLocalRandom.current().nextInt(10000));

    }

    // Ejercicio 2: Obtener datos adicionales
    public static void obtenerDatosAdicionales(List<Persona> personas) {
         Optional<Persona> personaMasJoven = personas.stream()
                .filter(persona -> Period.between(persona.getFechaNacimiento(), LocalDate.now()).getYears() >= 18)                 
                .min(Comparator.comparing(persona -> Period.between(persona.getFechaNacimiento(), LocalDate.now()).getYears())); 

        // Usar operador ternario para devolver el nombre si existe la persona más joven, de lo contrario un mensaje de error
        String resultadoJoven = personaMasJoven.isPresent()
                ? "Persona más joven mayor de edad: " + personaMasJoven.get().getNombre()
                : "No se encontró persona mayor de edad.";
        System.out.println(resultadoJoven);
        
        
        
        //Hotmail
        List<Persona> hotmailUsers = personas.stream()
                .filter(persona -> persona.getCorreo().contains("hotmail"))
                .collect(Collectors.toList());
        System.out.println("Personas con Hotmail: " + hotmailUsers);
        
        //Hombres
        List<Persona> hombres = personas.stream()
                .filter(persona -> persona.getSexo() == 'H')
                .collect(Collectors.toList());
        System.out.println("Hombres: " + hombres);
        //Mujeres
        List<Persona> mujeres = personas.stream()
                .filter(persona -> persona.getSexo() == 'M')
                .collect(Collectors.toList());
        System.out.println("Mujeres: " + mujeres);

    }
    
}
