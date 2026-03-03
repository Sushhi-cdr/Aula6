package com.bn.school.controllers;

import com.bn.school.models.EstudanteModel;
import com.bn.school.services.EstudanteServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Controlador
@RequestMapping("/estudantes") // Mapear
public class EstudanteController {

    @Autowired
    private EstudanteServices estudanteServices;

    @GetMapping
    public List<EstudanteModel> findAll(){
        return estudanteServices.findAll();
    }

    @PostMapping
    public EstudanteModel criarEstudante(@RequestBody EstudanteModel estudanteModel){
        return estudanteServices.criarEstudante(estudanteModel);
    }

    @DeleteMapping("/{id}") //URL basicamente
    public void deletarEstudante(@PathVariable Long id){
        estudanteServices.deletarEstudante(id);
    }

    @GetMapping("/{id}")
    public EstudanteModel buscarId(@PathVariable Long id){
        return estudanteServices.buscarPorId(id);
    }

    @GetMapping("/{id}")
    public EstudanteModel atualizarEstudante(@PathVariable Long id, EstudanteModel estudanteModel){
        return estudanteServices.atualizarEstudante(id, estudanteModel);
    }
}

