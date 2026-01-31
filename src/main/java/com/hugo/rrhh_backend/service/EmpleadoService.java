package com.hugo.rrhh_backend.service;


import com.hugo.rrhh_backend.dto.EmpleadoRequestDTO;
import com.hugo.rrhh_backend.model.Empleado;
import com.hugo.rrhh_backend.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository repository;


    public List<Empleado> listarTodos(){
        return repository.findAll();
    }


    public Empleado crear(EmpleadoRequestDTO dto){
        //validar no duplicados
        if(repository.existsByEmail(dto.email())){
            throw new IllegalArgumentException("El email ya esta registrado");
        }

        //mapeo manual(dto-->entidad)
        Empleado empleado= new Empleado();
        empleado.setNombre(dto.nombre());
        empleado.setEmail(dto.email());
        empleado.setSalario(dto.salario());
        empleado.setPuesto(dto.puesto());

        return repository.save(empleado);

    }





}
