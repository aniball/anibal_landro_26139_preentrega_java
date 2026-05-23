package com.techlab.articulo;

import java.util.Scanner;

import com.techlab.articulo.menu.MenuArticulos;
import com.techlab.articulo.menu.MenuCategorias;
import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Repositorio<Articulo> repositorioArticulos = new Repositorio<>();
        Repositorio<Categoria> repositorioCategorias = new Repositorio<>();

        MenuArticulos menuArticulos = new MenuArticulos(scanner, repositorioArticulos, repositorioCategorias);
        MenuCategorias menuCategorias = new MenuCategorias(scanner, repositorioCategorias, repositorioArticulos);

        int opcion = -1;

        do {
            System.out.println("\n========================================");
            System.out.println(" SISTEMA DE GESTIÓN - TIENDA PREENTREGA");
            System.out.println("========================================");
            System.out.println("1 - Menú de Artículos");
            System.out.println("2 - Menú de Categorías");
            System.out.println("0 - Salir");
            System.out.println("========================================");
            System.out.print("Ingrese una opción: ");

            opcion = leerEntero(scanner, "Ingrese una opción: ");

            switch (opcion) {
                case 1:
                    menuArticulos.ejecutar();
                    break;
                case 2:
                    menuCategorias.ejecutar();
                    break;
                case 0:
                    System.out.println("\nSaliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("\nError: la opción ingresada no es válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número entero válido.");
            }
        }
    }    
}
