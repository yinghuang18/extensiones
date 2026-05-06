package controlador;

import java.util.ArrayList;

import modelo.*;
import vista.BibliotecaVista;

public class BibliotecaController {

    private Biblioteca biblioteca;
    private BibliotecaVista bibliotecaVista;

    public BibliotecaController() {

        this.biblioteca = new Biblioteca();
    }

    public void registrarLibro(String codigo, String titulo, String autor) {
        Libro libro = new Libro(codigo, titulo, autor);
        try {
            biblioteca.agregarLibro(libro);
            bibliotecaVista.mostrarExitosamente("Libro registrado exitosamente: " + libro.getTitulo());
        } catch (LibroDuplicado e) {
            bibliotecaVista.mostrarExcepcion("No se pudo registrar el libro: " + e.getMessage());
        }
    }

    public void registrarUsuario(String id, String nombre, String correo) {
        Usuario usuario = new Usuario(id, nombre, correo);
        try {
            biblioteca.agregarUsuario(usuario);
            bibliotecaVista.mostrarExitosamente("Usuario registrado exitosamente: " + usuario.getNombre());
        } catch (UsuarioDuplicado e) {
            bibliotecaVista.mostrarExcepcion("No se pudo registrar el usuario: " + e.getMessage());
        }
    }

    public void prestarLibro(String idUsuario, String codigoLibro) {
        try{
            biblioteca.registrarPrestamo(idUsuario, codigoLibro);
            bibliotecaVista.mostrarExitosamente("Prestamo registrado exitosamente");
        } catch (LibroNoDisponible e) {
            bibliotecaVista.mostrarExcepcion("No se pudo registrar el prestamo del libro: " + e.getMessage());
        } catch (UsuarioNoExiste e) {
            bibliotecaVista.mostrarExcepcion("No se pudo registrar el prestamo del libro: " + e.getMessage());
        } catch (LibroNoExiste e) {
            bibliotecaVista.mostrarExcepcion("No se pudo registrar el prestamo del libro: " + e.getMessage());
        }
    }

    public void devolverLibro(String codigoLibro) {
        try {
            biblioteca.devolverLibro(codigoLibro);
            bibliotecaVista.mostrarExitosamente("Libro devuelto exitosamente");
        } catch (PrestamoNoActivo e) {
            bibliotecaVista.mostrarExcepcion("No se pudo devolver el libro: " + e.getMessage());
        }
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
    public void setVista(BibliotecaVista vista) {
        this.bibliotecaVista = vista;
    }

}
