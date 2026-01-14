//package com.blog.blog.repository;
//
//import com.blog.blog.model.Posteo;
//import org.springframework.stereotype.Repository;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class PosteoRepository implements IposteoRepository{
//    private final List<Posteo> posteos = new ArrayList<>();
//
//    public PosteoRepository(){
//        posteos.add(new Posteo(1L, "Vacaciones", "Fin de año", "diciembre 2025"));
//        posteos.add(new Posteo(2L, "Nuevo empleo", "Desarrollador Fullstack", "enero 2026"));
//        posteos.add(new Posteo(3L, "Grado", "Tecnólogo en análisis y desarrollo de software", "septiembre 2027"));
//        posteos.add(new Posteo(4L, "Certificación", "Bootcamp Generation 2026", "enero 2026"));
//    }
//
//    @Override
//    public List<Posteo> findAll() {
//        return posteos;
//    }
//
//    @Override
//    public Optional<Posteo> findById(Long id) {
//        for(Posteo posteo : posteos) {
//            if (posteo.getId().equals(id)) {
//                return posteo;
//            }
//        }
//        return null;
//    }
//
//    @Override
//    public Posteo save(Posteo posteo) {
//        posteos.add(posteo);
//        return posteo;
//    }
//}