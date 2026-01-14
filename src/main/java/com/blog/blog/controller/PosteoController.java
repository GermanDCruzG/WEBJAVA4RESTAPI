package com.blog.blog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.blog.blog.model.Posteo;
import com.blog.blog.service.PosteoService;

@RestController
@RequestMapping("/posteos")
public class PosteoController {
    private  final PosteoService posteoService;
    @Autowired
    public PosteoController(PosteoService posteoService) {
        this.posteoService = posteoService;
    }

    @GetMapping
    public List<Posteo> listaPosteos(){
        return posteoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Posteo obtenerPorId(@PathVariable Long id){
        return posteoService.obtenerPorId(id)
            .orElse(new Posteo());
    }

    @PostMapping("/crear")
    public ResponseEntity<String> guardarPosteo(@RequestBody Posteo posteo){
        posteoService.guardarPosteo(posteo);
        return ResponseEntity.ok("Post publicado con éxito");
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Posteo> actualizarPosteo(@PathVariable Long id, @RequestBody Posteo posteo){
        Posteo actualizado = posteoService.obtenerPorId(id)
                .map(p -> {
//                    p.setId(posteo.getId());
                    p.setTitulo(posteo.getTitulo());
                    p.setContenido(posteo.getContenido());
                    p.setFecha(posteo.getFecha());
                    return p;
                })
                .map(posteoService::guardarPosteo)
                .orElseThrow(() -> new RuntimeException("Post no encontrado"));
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarPosteo(@PathVariable Long id){
        posteoService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Post no encontrado"));
        posteoService.eliminarPosteo(id);
        return ResponseEntity.ok("Post eliminado con éxito");
    }

}