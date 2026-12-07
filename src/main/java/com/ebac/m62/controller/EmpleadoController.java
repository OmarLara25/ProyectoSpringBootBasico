package com.ebac.m62.controller;

import com.ebac.m62.model.Empleado;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api")
public class EmpleadoController {

    private final List<Empleado> empleados = new ArrayList<>(
            List.of(
                    new Empleado(1L, "Omar Lara", "Desarrollador Java", 25000),
                    new Empleado(2L, "Carlos Pérez", "Analista", 22000),
                    new Empleado(3L, "Aaron Ríos", "Soporte Técnico", 20000)
            )
    );


    // GET - Obtener todos los empleados
    @GetMapping("/empleados")
    public ResponseEntity<?> obtenerEmpleados() {

        if (empleados.isEmpty()) {
            return ResponseEntity.status(404)
                    .body("No existen empleados registrados.");
        }

        for (Empleado empleado : empleados) {
            System.out.println("ID: " + empleado.getId());
            System.out.println("Nombre: " + empleado.getNombre());
            System.out.println("Puesto: " + empleado.getPuesto());
            System.out.println("Salario: " + empleado.getSalario());
        }

        return ResponseEntity.ok(empleados);
    }

    // GET - Obtener empleado por ID
    @GetMapping("/empleados/{id}")
    public ResponseEntity<?> obtenerEmpleadoPorId(@PathVariable Long id) {

       for(Empleado empleado : empleados){

           if(empleado.getId().equals(id)){

               System.out.println("Nombre: " + empleado.getNombre());
               System.out.println("Puesto: " + empleado.getSalario());
               System.out.println("Salario " + empleado.getSalario());

               return ResponseEntity.ok(empleado);
           }
       }

       return ResponseEntity.status(404).
               body("No Existe el Empleado con el ID: " + id);
    }

    // POST - Crear empleado
    @PostMapping("/empleados")
    public ResponseEntity<Empleado> crearEmpleado(
            @RequestBody Empleado empleado) {

        empleados.add(empleado);

        System.out.println("Empleado creado: " + empleado);

        return ResponseEntity.ok(empleado);
    }


    // PUT - Actualizar empleado
    @PutMapping("/empleados/{id}")
    public ResponseEntity<?> actualizarEmpleado(
            @PathVariable Long id,
            @RequestBody Empleado empleadoActualizado) {

        System.out.println("Id recibido: " + id);

        for( Empleado empleado : empleados){

            if( empleado.getId().equals(id)){

                System.out.println("Empleado: " +
                        empleado.getNombre() + " Con el Puesto: " + empleado.getPuesto());

                empleado.setNombre(empleadoActualizado.getNombre());
                empleado.setPuesto(empleadoActualizado.getPuesto());
                empleado.setSalario(empleadoActualizado.getSalario());

                System.out.println("Empleado: " +
                        empleado.getNombre() + " " +  " se actualizo su puesto: " +
                        empleado.getPuesto());

                return ResponseEntity.ok(empleado);
            }
        }

        return ResponseEntity.status(404)
                .body("No existe el empleado con ese ID: " + id);
    }

    // DELETE - Eliminar empleado
    @DeleteMapping("/empleados/{id}")
    public ResponseEntity<?> eliminarEmpleado(
            @PathVariable Long id) {

        System.out.println("Id recibido: " + id);

        if (empleados.isEmpty()) {
            return ResponseEntity.status(404)
                    .body("No existen empleados para eliminar.");
        }

        for (int i = 0; i < empleados.size(); i++) {

            Empleado empleado = empleados.get(i);

            if (empleado.getId().equals(id)) {

                empleados.remove(i);

                System.out.println("Empleado eliminado: " + empleado);

                if (empleados.isEmpty()) {
                    return ResponseEntity.ok(
                            "Empleado eliminado correctamente. Ya no existen más empleados."
                    );
                }

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.status(404)
                .body("No existe el empleado con ese ID: " + id);
    }

}
