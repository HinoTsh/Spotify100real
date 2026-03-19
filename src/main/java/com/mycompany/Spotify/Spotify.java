/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.Spotify;
import java.util.Scanner;

public class Spotify {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Playlist p = new Playlist("LACABRA");

        int opcion;

        do {
            System.out.println("\n--- SPOTIFY ---");
            System.out.println("1. Agregar canción");
            System.out.println("2. Mostrar playlist");
            System.out.println("3. Buscar canción");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();

                    System.out.print("Artista: ");
                    String artista = sc.nextLine();

                    System.out.print("Duracion (segundos): ");
                    int duracion = sc.nextInt();

                    p.agregarCancion(titulo, artista, duracion);
                    System.out.println("Canción agregada ");
                    break;

                case 2:
                    p.mostrarPlaylist();
                    break;

                case 3:
                    System.out.print("Ingresa el titulo a buscar: ");
                    String buscar = sc.nextLine();
                    boolean existe = p.buscarCancion(buscar);
                    System.out.println("Existe: " + existe);
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 4);

        sc.close();
    }
}