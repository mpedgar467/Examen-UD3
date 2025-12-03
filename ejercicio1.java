package examen;

import java.util.Scanner;

class DNIInvalidoException extends Exception {
    public DNIInvalidoException(String mensaje) {
        super(mensaje);
    }
}
public class ejercicio1 {
    public static String leerDNI() throws DNIInvalidoException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el DNI (8 números y 1 letra para seguir hacia delante) : ");
        String dni = sc.nextLine();

        if (!dni.matches("^[0-9]{8}[a-zA-Z]$")) { //
            throw new DNIInvalidoException(
                "Formato de DNI inválido. Debe ser 8 números y una letra.");
        }
		return dni; 
    }

    public static String cambiarDigito(String dni, int posicion, char NuevoValor)
            throws DNIInvalidoException {

        // Validaciones las posiciones de los numeros
        if (posicion < 1 || posicion > 8) {
            throw new DNIInvalidoException(
                "La posición debe estar entre 1 y 8.");
        }
        if (!Character.isDigit(NuevoValor)) {//Vamos a introducir un nuevo digito.
            throw new DNIInvalidoException(
            		"El nuevo valor debe ser un dígito numérico.");
        }
        char[] array = dni.toCharArray();
        array[posicion - 1] = NuevoValor;
        array[8] = Character.toUpperCase(array[8]);
        return new String(array);
    }

    public static void main(String[] args) {
    	 try {
             String dni = leerDNI();
             System.out.println("DNI válido: " + dni.toUpperCase());
             String dniCambio = cambiarDigito(dni, 3, '9');
             System.out.println("DNI modificado: " + dniCambio);
             
         } catch (DNIInvalidoException e) {
             System.out.println("Error: " + e.getMessage());
        }
    }
}



