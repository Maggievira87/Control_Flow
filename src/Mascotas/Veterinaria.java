package Mascotas;
public class Veterinaria {
    public static void clasificarMascota(String tipoAnimal, int edad) {

        System.out.println("\n --- 1. Clasificación de mascota ---");
        // Mascotas Calcular

        String tipo = tipoAnimal.toLowerCase();
        String veterinario = "";

        switch (tipo) {
            case "perro":
                veterinario = "Veterinario Canino";
                System.out.println("Tipo: Perro → Veterinario Canino");
                break;

            case "gato":
                veterinario = "Veterinario Felino";
                System.out.println("Tipo: Gato → Veterinario Felino");
                break;

            case "ave":
                veterinario = "Veterinario de Animales Exóticos";
                System.out.println("Tipo: Ave → Veterinario de Animales Exóticos");
                break;

            default:
                veterinario = "Veterinario General";
                System.out.println("Tipo: Otro → Veterinario General");
        }


        if ((tipo.equals("perro") || tipo.equals("gato")) && edad > 5) {
            System.out.println("Recomendación: Vacunación adicional necesaria.");
        } else {
            System.out.println("Recomendación: No requiere vacunación adicional.");
        }

        System.out.println("Veterinario asignado: " + veterinario);
    }
}


