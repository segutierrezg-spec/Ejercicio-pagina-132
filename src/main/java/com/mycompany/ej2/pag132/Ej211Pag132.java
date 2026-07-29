/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ej2.pag132;

import java.util.Scanner;

public class Ej211Pag132 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el nombre del artículo: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingrese el autor: ");
        String autor = entrada.nextLine();

        System.out.print("Ingrese las palabras claves: ");
        String palabrasClaves = entrada.nextLine();

        System.out.print("Ingrese el nombre de la publicación: ");
        String nombrePublicacion = entrada.nextLine();

        System.out.print("Ingrese el año: ");
        int anio = Integer.parseInt(entrada.nextLine());

        System.out.print("Ingrese el resumen: ");
        String resumen = entrada.nextLine();

        // Se utiliza el tercer constructor, como indica el enunciado.
        ArticuloCientifico articulo = new ArticuloCientifico(
                nombre, autor, palabrasClaves, nombrePublicacion, anio, resumen);

        articulo.imprimirAtributos();
        entrada.close();
    }
}