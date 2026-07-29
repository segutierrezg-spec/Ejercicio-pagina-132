/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ej2.pag132;

public class ArticuloCientifico {
    String nombre;
    String autor;
    String palabrasClaves;
    String nombrePublicacion;
    int anio;
    String resumen;

    public ArticuloCientifico(String nombre, String autor) {
    this.nombre = nombre;
    this.autor = autor;
}

public ArticuloCientifico(String nombre, String autor,
        String palabrasClaves, String nombrePublicacion, int anio) {

    this(nombre, autor);
    this.palabrasClaves = palabrasClaves;
    this.nombrePublicacion = nombrePublicacion;
    this.anio = anio;
}

public ArticuloCientifico(String nombre, String autor,
        String palabrasClaves, String nombrePublicacion,
        int anio, String resumen) {

    this(nombre, autor, palabrasClaves, nombrePublicacion, anio);
    this.resumen = resumen;
}

    public void imprimirAtributos() {
        System.out.println("Nombre del articulo: " + nombre);
        System.out.println("Autor: " + autor);
        System.out.println("Palabras claves: " + palabrasClaves);
        System.out.println("Nombre de la publicacion: " + nombrePublicacion);
        System.out.println("Año: " + anio);
        System.out.println("Resumen: " + resumen);
    }
}
