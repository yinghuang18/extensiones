package controlador;

import java.util.ArrayList;

import modelo.*;

public class BibliotecaController {

    private Biblioteca biblioteca;

    public BibliotecaController() {
        this.biblioteca = new Biblioteca();
    }

    public void registrarLibro(String codigo, String titulo, String autor) {
        Libro libro = new Libro(codigo, titulo, autor);
        try {
            biblioteca.agregarLibro(libro);
        } catch (LibroDuplicado e) {
            System.out.println("No se pudo registrar el libro: " + e.getMessage());
        }
    }

    public void registrarUsuario(String id, String nombre, String correo) {
        Usuario usuario = new Usuario(id, nombre, correo);
        try {
            biblioteca.agregarUsuario(usuario);
        } catch (UsuarioDuplicado e) {
            System.out.println("No se pudo registrar el usuario: " + e.getMessage());
        }
    }

    public void prestarLibro(String idUsuario, String codigoLibro) {
        biblioteca.registrarPrestamo(idUsuario, codigoLibro);
    }

    public void devolverLibro(String codigoLibro) {
        biblioteca.devolverLibro(codigoLibro);
    }

    public ArrayList<Libro> obtenerLibros() {
        return biblioteca.listarLibros();
    }

    public ArrayList<Usuario> obtenerUsuarios() {
        return biblioteca.listarUsuarios();
    }

    public ArrayList<Prestamo> obtenerPrestamosActivos() {
        return biblioteca.listarPrestamosActivos();
    }
}
