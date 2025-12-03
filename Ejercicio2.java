package examen;

import java.util.Scanner;

public class Ejercicio2 {

    static void rellenaEncuesta(String[][] encuesta) {
        Scanner sc = new Scanner(System.in);
        int inicio = 0;

        while (inicio < encuesta.length) {
            System.out.print("Introduce código postal, o pon (fin) si quieres terminar ya: ");
            String codigo = sc.nextLine();
            if (codigo.equalsIgnoreCase("fin")) {
                break;
            }
            encuesta[inicio][0] = codigo;

            System.out.print("Introduce la edad que tienes: ");
            encuesta[inicio][1] = sc.nextLine();
            
            System.out.print("Si eres masculino introduce ( M ), por lo contrario introduce ( F ): " );
            encuesta[inicio][2]=sc.nextLine().toUpperCase();
            inicio++;
        }
    }
    static void muestraResultados(String[][] encuesta) {
        System.out.println("<<- Resultados de la encuesta ->>");
        for (String[] persona : encuesta) {
            if (persona[0]!= null) {
                System.out.println("Código Postal: " + persona[0] +", Edad: " + persona[1] +", Sexo: " + persona[2]);
            }
        }
    }
    //Vamos a calcular la edad de la media.
static int calculaMediaEdad(String[][] encuesta, char sexo, int codigoPostal) {
    int suma = 0;
    int contador = 0;

    for (String[] persona : encuesta) {
        if (persona[0] != null) {

            int codigop = Integer.parseInt(persona[0]);
            int edad = Integer.parseInt(persona[1]);
            char sex = persona[2].charAt(0);

            if (codigop == codigoPostal && sex == Character.toUpperCase(sex)) {
                suma += edad;
                contador++;
            	}
        	}
    	}
    	if (contador == 0) {
    		return 0; 
    	}
    		return suma / contador;
	}
	public static void main(String[] args) {
		    Scanner sc = new Scanner(System.in);
		    String[][] encuesta = new String[500][3];
		    
		    rellenaEncuesta(encuesta);
		    muestraResultados(encuesta);
		
		    System.out.print("Introduce código postal para calcular media: ");
		    int codigop = Integer.parseInt(sc.nextLine());
		
		    System.out.print("Introduce sexo pon (M) o (F): ");
		    char sexo = sc.nextLine().toUpperCase().charAt(0);
		
			int media = calculaMediaEdad(encuesta, sexo, codigop);
		
		    System.out.println("La media de edad asociada al CP " + codigop + " y sexo " + sexo + " es de: " + media);
			}
	}
		
	