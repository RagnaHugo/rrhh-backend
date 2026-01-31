package com.hugo.rrhh_backend.controller;


import com.hugo.rrhh_backend.dto.EmpleadoRequestDTO;
import com.hugo.rrhh_backend.model.Empleado;
import com.hugo.rrhh_backend.service.EmpleadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/empleados")
@RequiredArgsConstructor
@Tag(name="RRHH Empleados", description="Controlador para gestionar empleados")
public class EmpleadoController {

    private final EmpleadoService service;

    @Operation(summary = "Obtener lista de empleados",description = "Retorno todos los empleados registrados")
    @GetMapping
    public ResponseEntity<List<Empleado>> listar(){
        return ResponseEntity.ok(service.listarTodos());
    }


    @PostMapping
    public ResponseEntity<Empleado> crear(@Valid @RequestBody EmpleadoRequestDTO dto){
        // @Valid activa las anotaciones del DTO, Si falla , Spring lanza error 400 automaticamente.
        return new ResponseEntity<>(service.crear(dto), HttpStatus.CREATED);
    }



}
