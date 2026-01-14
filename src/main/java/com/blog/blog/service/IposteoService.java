package com.blog.blog.service;

import java.util.List;
import java.util.Optional;
import com.blog.blog.model.Posteo;

public interface IposteoService {
    List<Posteo> obtenerTodos();
    Optional<Posteo> obtenerPorId(Long id);
    Posteo guardarPosteo(Posteo posteo);

    //Metodo para eliminar posteo
    void eliminarPosteo(Long id);

    //Metodo para editar posteo
    void editarPosteo(Long id, Posteo posteoActualizado);
}