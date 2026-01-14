package com.blog.blog.service;

import com.blog.blog.model.Posteo;
import com.blog.blog.repository.IposteoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PosteoService implements IposteoService{

    private final IposteoRepository posteoRepository;

    @Autowired
    public PosteoService(IposteoRepository posteoRepository) {
        this.posteoRepository = posteoRepository;
    }

    @Override
    public List<Posteo> obtenerTodos() {
        return posteoRepository.findAll();
    }

    @Override
    public Optional<Posteo> obtenerPorId(Long id) {
        return posteoRepository.findById(id);
    }

    @Override
    public Posteo guardarPosteo(Posteo posteo) {
        return posteoRepository.save(posteo);
    }

    @Override
    public void eliminarPosteo(Long id) {
        posteoRepository.deleteById(id);
    }

    @Override
    public void editarPosteo(Long id, Posteo posteoActualizado) {
        //Saber si existe
        Posteo posteoExistente = posteoRepository.findById(id).orElseThrow(() -> new RuntimeException("Post no encontrado con el id: " + id));

            //Actualizar los campos de post existente
        if (posteoExistente != null){
            posteoExistente.setTitulo(posteoActualizado.getTitulo());
            posteoExistente.setContenido(posteoActualizado.getContenido());
            posteoExistente.setFecha(posteoActualizado.getFecha());

            // Guardo el post actualizado
            posteoRepository.save(posteoExistente);
        } else {
            throw new RuntimeException("Post no encontrada con el id: " + id);
        }
    }
}