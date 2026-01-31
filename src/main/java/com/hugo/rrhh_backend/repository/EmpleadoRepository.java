package com.hugo.rrhh_backend.repository;

import com.hugo.rrhh_backend.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado,Long> {

    //metodo custom para buscar por email
    boolean existsByEmail(String email);

}
