package com.matias.taller_motos_api.controller;

import com.matias.taller_motos_api.model.Moto;
import com.matias.taller_motos_api.service.MotoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/motos")
public class MotoController {

    private final MotoService motoService;

    public MotoController(MotoService motoService) {
        this.motoService = motoService;
    }

    @GetMapping
    public List<Moto> listar(@RequestParam(required = false) String marca) {
        if (marca == null) {
            return motoService.listar();
        }
        return motoService.buscarPorMarca(marca);
    }

    @GetMapping("/{matricula}")
    public ResponseEntity<Moto> buscarPorMatricula(@PathVariable String matricula) {
        Moto moto = motoService.buscarPorMatricula(matricula);
        if (moto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(moto);
    }

    @PostMapping
    public ResponseEntity<Moto> crear(@Valid @RequestBody Moto moto) {
        Moto motoCreada = motoService.crear(moto);
        if (motoCreada == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(motoCreada);
    }

    @DeleteMapping("/{matricula}")
    public ResponseEntity<Void> borrar(@PathVariable String matricula) {
        if (!motoService.borrar(matricula)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{matricula}")
    public ResponseEntity<Moto> actualizar(@PathVariable String matricula, @Valid @RequestBody Moto moto) {
        Moto actualizada = motoService.actualizar(matricula, moto);
        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizada);
    }

}