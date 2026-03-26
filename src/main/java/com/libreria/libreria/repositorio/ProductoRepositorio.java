package com.libreria.libreria.repositorio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.libreria.libreria.modelo.Producto;

@Repository
public class ProductoRepositorio {
    private List<Producto>listaProducto=new ArrayList<>();

    private ProductoRepositorio(){
        listaProducto.add(new Producto("Huevo",250,"Comida"));
        listaProducto.add(new Producto("libro",10000,"libros"));
    }

    public List<Producto>findAll(){
        return listaProducto;
    }

    public boolean agregar(Producto producto){
        listaProducto.add(producto);
        return true;
    }

    public boolean eliminar(String nombre){
        for (Producto producto : listaProducto) {
            if (producto.getNombre().equals(nombre)) {
                listaProducto.remove(producto);
                return true;
            }
            
        }
        return false;
    }

}
