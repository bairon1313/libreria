package com.libreria.libreria.servicio;

import java.util.List;

import org.springframework.stereotype.Service;

import com.libreria.libreria.modelo.Producto;
import com.libreria.libreria.repositorio.ProductoRepositorio;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServicio {

    private final ProductoRepositorio productorepositorio;

    public List<Producto>obtenerProductos(){
        return productorepositorio.findAll();
    }

    public boolean guardarProducto(Producto producto){
        return productorepositorio.agregar(producto);

    }

    public boolean eliminarProducto(String nombre){
        return productorepositorio.eliminar(nombre);
    }

}   
