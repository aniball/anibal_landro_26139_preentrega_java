package com.techlab.articulo.menu;

import java.util.Scanner;

import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;

public class MenuCategorias extends Menu {

    private Repositorio<Categoria> repositorioCategorias;
    private Repositorio<Articulo> repositorioArticulos;

    public MenuCategorias(Scanner scanner) {
        super(scanner);
    }

    public MenuCategorias(Scanner scanner, Repositorio<Categoria> repositorioCategorias,
            Repositorio<Articulo> repositorioArticulos) {
        super(scanner);
        this.repositorioCategorias = repositorioCategorias;
        this.repositorioArticulos = repositorioArticulos;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ CATEGORÍAS ---");
        System.out.println("1 - Ingresar categoría");
        System.out.println("2 - Listar categorías");
        System.out.println("3 - Consultar categoría");
        System.out.println("4 - Modificar categoría");
        System.out.println("5 - Eliminar categoría");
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
                    ingresarCategoria();
                    break;
                case 2:
                    listarCategorias();
                    break;
                case 3:
                    consultarCategoria();
                    break;
                case 4:
                    modificarCategoria();
                    break;
                case 5:
                    eliminarCategoria();
                    break;
                case 0:
                    System.out.println("\nVolviendo al menú principal...");
                    break;
                default:
                    System.out.println("\nError: la opción ingresada no es válida.");
            }
        } while (opcion != 0);
    }

    private void ingresarCategoria() {
        System.out.println("\n--- ALTA DE CATEGORÍA ---");
        String nombre = pedirNombreCategoria(null);
        String descripcion = pedirDescripcionCategoria();
        int codigo = generarCodigoCategoria();

        Categoria categoria = new Categoria(codigo, nombre, descripcion);
        repositorioCategorias.agregar(categoria);
        System.out.println("\n¡Categoría creada exitosamente con el código " + codigo + "!");
    }

    private void listarCategorias() {
        if (repositorioCategorias.estaVacio()) {
            System.out.println("\nNo hay categorías cargadas.");
            return;
        }
        System.out.println("\n--- LISTADO DE CATEGORÍAS ---");
        for (Categoria c : repositorioCategorias.listar()) {
            System.out.println(c);
        }
    }

    private void consultarCategoria() {
        if (repositorioCategorias.estaVacio()) {
            System.out.println("\nNo hay categorías cargadas.");
            return;
        }

        listarCategorias();

        int codigo = leerEntero("\nIngrese el código de la categoría a consultar: ");
        Categoria categoria = repositorioCategorias.buscarPorCodigo(codigo);
        if (categoria == null) {
            System.out.println("Error: no existe una categoría con ese código.");
            return;
        }
        System.out.println("\nCategoría encontrada:");
        System.out.println(categoria);
    }

    private void modificarCategoria() {
        if (repositorioCategorias.estaVacio()) {
            System.out.println("\nNo hay categorías cargadas para modificar.");
            return;
        }
        listarCategorias();
        int codigo = leerEntero("\nIngrese el código de la categoría a modificar: ");
        Categoria c = repositorioCategorias.buscarPorCodigo(codigo);
        if (c == null) {
            System.out.println("Error: no existe una categoría con ese código.");
            return;
        }
        System.out.println("\nIngrese los nuevos datos:");
        String nuevoNombre = pedirNombreCategoria(c.getNombre());
        String nuevaDesc = pedirDescripcionCategoria();
        
        c.setNombre(nuevoNombre);
        c.setDescripcion(nuevaDesc);
        System.out.println("\n¡Categoría modificada exitosamente!");
    }

    private void eliminarCategoria() {
        if (repositorioCategorias.estaVacio()) {
            System.out.println("\nNo hay categorías cargadas para eliminar.");
            return;
        }
        listarCategorias();
        int codigo = leerEntero("\nIngrese el código de la categoría a eliminar: ");
        Categoria c = repositorioCategorias.buscarPorCodigo(codigo);
        if (c == null) {
            System.out.println("Error: no existe una categoría con ese código.");
            return;
        }
        if (categoriaTieneArticulosAsociados(c)) {
            System.out.println("Error: no se puede eliminar la categoría porque tiene artículos asociados.");
            return;
        }
        System.out.print("¿Está seguro de que desea eliminar esta categoría? (s/n): ");
        String confirmacion = scanner.nextLine();
        if (confirmacion.trim().equalsIgnoreCase("s")) {
            repositorioCategorias.eliminar(c);
            System.out.println("\n¡Categoría eliminada exitosamente!");
        } else {
            System.out.println("\nEliminación cancelada.");
        }
    }

    private String pedirNombreCategoria(String nombreActual) {
        while (true) {
            System.out.print("Ingrese el nombre de la categoría: ");
            String nombre = scanner.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("Error: el nombre no puede estar vacío.");
                continue;
            }
            if (nombreActual != null && nombre.equalsIgnoreCase(nombreActual)) {
                return nombre; 
            }
            boolean existe = repositorioCategorias.listar().stream()
                    .anyMatch(c -> c.getNombre().equalsIgnoreCase(nombre));
            if (existe) {
                System.out.println("Error: ya existe una categoría con ese nombre.");
            } else {
                return nombre;
            }
        }
    }

    private String pedirDescripcionCategoria() {
        String desc = "";
        while (desc.isEmpty()) {
            System.out.print("Ingrese la descripción de la categoría: ");
            desc = scanner.nextLine().trim();
            if (desc.isEmpty()) {
                System.out.println("Error: la descripción no puede estar vacía.");
            }
        }
        return desc;
    }

    private int generarCodigoCategoria() {
        return repositorioCategorias.listar().stream()
                .mapToInt(Categoria::getCodigo)
                .max().orElse(0) + 1;
    }

    private boolean categoriaTieneArticulosAsociados(Categoria categoria) {
        return repositorioArticulos.listar().stream()
                .anyMatch(a -> a.getCategoria() != null && a.getCategoria().getCodigo() == categoria.getCodigo());
    }
}
