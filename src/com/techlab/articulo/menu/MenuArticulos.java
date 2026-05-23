package com.techlab.articulo.menu;

import java.util.List;
import java.util.Scanner;

import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.ArticuloAlimenticio;
import com.techlab.articulo.model.ArticuloElectronico;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;

public class MenuArticulos extends Menu {

    private Repositorio<Articulo> repositorioArticulos;
    private Repositorio<Categoria> repositorioCategorias;

    public MenuArticulos(Scanner scanner) {
        super(scanner);
    }

    public MenuArticulos(Scanner scanner, Repositorio<Articulo> repositorioArticulos,
            Repositorio<Categoria> repositorioCategorias) {
        super(scanner);
        this.repositorioArticulos = repositorioArticulos;
        this.repositorioCategorias = repositorioCategorias;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ ARTÍCULOS ---");
        System.out.println("1 - Ingresar artículo");
        System.out.println("2 - Listar artículos");
        System.out.println("3 - Consultar artículo");
        System.out.println("4 - Modificar artículo");
        System.out.println("5 - Eliminar artículo");
        System.out.println("0 - Volver");
    }

    @Override
    public void ejecutar() {
        int opcion;

        do {
            mostrarMenu();
            System.out.print("Ingrese una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    ingresarArticulo();
                    break;
                case 2:
                    listarArticulos();
                    break;
                case 3:
                    consultarArticulo();
                    break;
                case 4:
                    modificarArticulo();
                    break;
                case 5:
                    eliminarArticulo();
                    break;
                case 0:
                    System.out.println("\nVolviendo al menú principal...");
                    break;
                default:
                    System.out.println("\nError: la opción ingresada no es válida.");
            }
        } while (opcion != 0);
    }

    private void ingresarArticulo() {
        System.out.println("\n--- ALTA DE ARTÍCULO ---");

        // Verifica que existan categorías cargadas.
        if (repositorioCategorias.estaVacio()) {
            System.out.println("Error: No se pueden crear artículos porque no hay categorías cargadas.");
            return;
        }

        int tipo = 0;
        while (tipo != 1 && tipo != 2) {
            System.out.print("Seleccione el tipo (1 - Electrónico, 2 - Alimenticio): ");
            try {
                tipo = Integer.parseInt(scanner.nextLine());
                if (tipo != 1 && tipo != 2) {
                    System.out.println("Error: Opción inválida. Ingrese 1 o 2.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número entero válido.");
            }
        }

        String nombre = pedirNombreArticulo();
        double precio = pedirPrecioArticulo();
        Categoria categoria = pedirCategoriaExistente();
        int codigo = generarCodigoArticulo();

        Articulo articulo;

        if (tipo == 1) {
            int garantia = pedirGarantia();
            articulo = new ArticuloElectronico(codigo, nombre, precio, categoria, garantia);
        } else {
            int diasVencimiento = pedirDiasParaVencimiento();
            articulo = new ArticuloAlimenticio(codigo, nombre, precio, categoria, diasVencimiento);
        }

        repositorioArticulos.agregar(articulo);
        System.out.println("\n¡Artículo creado exitosamente con el código " + codigo + "!");
    }

    private String pedirNombreArticulo() {
        String nombre = "";
        while (nombre.trim().isEmpty()) {
            System.out.print("Ingrese el nombre del artículo: ");
            nombre = scanner.nextLine();
            if (nombre.trim().isEmpty()) {
                System.out.println("Error: El nombre no puede estar vacío.");
            }
        }
        return nombre.trim();
    }

    private double pedirPrecioArticulo() {
        double precio = -1;
        while (precio < 0) {
            System.out.print("Ingrese el precio del artículo: ");
            try {
                precio = Double.parseDouble(scanner.nextLine());
                if (precio < 0) {
                    System.out.println("Error: El precio no puede ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un valor decimal válido.");
            }
        }
        return precio;
    }

    private Categoria pedirCategoriaExistente() {
        System.out.println("Categorías disponibles:");
        for (Categoria c : repositorioCategorias.listar()) {
            System.out.println(c.getCodigo() + " - " + c.getNombre());
        }

        Categoria categoria = null;
        while (categoria == null) {
            System.out.print("Ingrese el código de la categoría: ");
            try {
                int cod = Integer.parseInt(scanner.nextLine());
                categoria = repositorioCategorias.buscarPorCodigo(cod);
                if (categoria == null) {
                    System.out.println("Error: La categoría no existe.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número de código válido.");
            }
        }
        return categoria;
    }

    private int pedirGarantia() {
        int garantia = -1;
        while (garantia < 0) {
            System.out.print("Ingrese la garantía en meses: ");
            try {
                garantia = Integer.parseInt(scanner.nextLine());
                if (garantia < 0) {
                    System.out.println("Error: La garantía no puede ser negativa.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
            }
        }
        return garantia;
    }

    private int pedirDiasParaVencimiento() {
        int dias = -1;
        while (dias < 0) {
            System.out.print("Ingrese los días para vencimiento: ");
            try {
                dias = Integer.parseInt(scanner.nextLine());
                if (dias < 0) {
                    System.out.println("Error: Los días no pueden ser negativos.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
            }
        }
        return dias;
    }

    private int generarCodigoArticulo() {
        int max = 0;
        for (Articulo a : repositorioArticulos.listar()) {
            if (a.getCodigo() > max) {
                max = a.getCodigo();
            }
        }
        return max + 1;
    }

    private void listarArticulos() {
        List<Articulo> articulos = repositorioArticulos.listar();

        if (articulos.isEmpty()) {
            System.out.println("\nNo hay artículos cargados para mostrar.");
            return;
        }

        System.out.println("\nListado de artículos:");
        for (Articulo articulo : articulos) {
            System.out.println(articulo);
        }
    }

    private void consultarArticulo() {

        if (repositorioArticulos.estaVacio()) {
            System.out.println("\nNo hay artículos cargados.");
            return;
        }

        listarArticulos();

        int codigo = leerEntero("\nIngrese el código del artículo a consultar: ");

        Articulo articulo = repositorioArticulos.buscarPorCodigo(codigo);

        if (articulo == null) {
            System.out.println("\nError: no existe un artículo con ese código.");
            return;
        }

        System.out.println("\nArtículo encontrado:");
        System.out.println(articulo);
    }

    private void modificarArticulo() {
        System.out.println("\n--- MODIFICAR ARTÍCULO ---");

        if (repositorioArticulos.estaVacio()) {
            System.out.println("Error: No hay artículos cargados para modificar.");
            return;
        }

        listarArticulos();

        int codigo = leerEntero("\nIngrese el código del artículo a modificar: ");
        Articulo articulo = repositorioArticulos.buscarPorCodigo(codigo);

        if (articulo == null) {
            System.out.println("Error: no existe un artículo con ese código.");
            return;
        }

        System.out.println("\nIngrese los nuevos datos del artículo:");
        articulo.setNombre(pedirNombreArticulo());
        articulo.setPrecio(pedirPrecioArticulo());
        articulo.setCategoria(pedirCategoriaExistente());

        if (articulo instanceof ArticuloElectronico) {
            ((ArticuloElectronico) articulo).setGarantiaMeses(pedirGarantia());
        } else if (articulo instanceof ArticuloAlimenticio) {
            ((ArticuloAlimenticio) articulo).setDiasParaVencimiento(pedirDiasParaVencimiento());
        }

        System.out.println("\n¡Artículo modificado exitosamente!");
    }

    private void eliminarArticulo() {
        System.out.println("\n--- ELIMINAR ARTÍCULO ---");

        if (repositorioArticulos.estaVacio()) {
            System.out.println("Error: No hay artículos cargados para eliminar.");
            return;
        }

        listarArticulos();

        int codigo = leerEntero("\nIngrese el código del artículo a eliminar: ");
        Articulo articulo = repositorioArticulos.buscarPorCodigo(codigo);

        if (articulo == null) {
            System.out.println("Error: no existe un artículo con ese código.");
            return;
        }

        System.out.println("\nArtículo a eliminar:");
        System.out.println(articulo);

        System.out.print("¿Está seguro de que desea eliminar este artículo? (s/n): ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.trim().equalsIgnoreCase("s")) {
            repositorioArticulos.eliminar(articulo);
            System.out.println("\n¡Artículo eliminado exitosamente!");
        } else {
            System.out.println("\nEliminación cancelada.");
        }
    }
}
