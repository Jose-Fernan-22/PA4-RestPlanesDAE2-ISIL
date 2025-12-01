package com.init.RestPlanesDAE2.Rest;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.init.RestPlanesDAE2.entity.Planes;
import com.init.RestPlanesDAE2.repository.PlanRepository;

@RestController
@RequestMapping("/api/planes")
public class PlanRest{

    @Autowired
    private PlanRepository planRepository; // 🟢 Inyección directa del repositorio

    // 1. Listar todos (GET)
    @GetMapping
    public ResponseEntity<List<Planes>> listar() {
        return ResponseEntity.ok(planRepository.findAll());
    }

    // 2. Buscar por ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Planes> buscar(@PathVariable Long id) {
        Optional<Planes> planes = planRepository.findById(id);
        if (planes.isPresent()) {
            return ResponseEntity.ok(planes.get());
        }
        return ResponseEntity.notFound().build(); 
    }

    // 3. Crear (POST)
    @PostMapping
    public ResponseEntity<Planes> crear(@RequestBody Planes planes) {
        // Al usar save() sin ID, JPA crea uno nuevo
    	planes.setIdPlan(null);
    	Planes nuevo = planRepository.save(planes);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);//201
    }

    // 4. Editar (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Planes> editar(@PathVariable Long id, @RequestBody Planes planDetalle) {
        Optional<Planes> planOptional = planRepository.findById(id);
        
        if (planOptional.isPresent()) {
            Planes planDb = planOptional.get();
            
            // Actualizamos los datos
            planDb.setNombrePlan(planDetalle.getNombrePlan());
            planDb.setCategoria(planDetalle.getCategoria());
            planDb.setDuracionMeses(planDetalle.getDuracionMeses());
            planDb.setEntrenamientosPorMes(planDetalle.getEntrenamientosPorMes());
            planDb.setPrecio(planDetalle.getPrecio());
            planDb.setMaxFaltasPermitidas(planDetalle.getMaxFaltasPermitidas());
            
            return ResponseEntity.ok(planRepository.save(planDb));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 5. Eliminar (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (planRepository.existsById(id)) {
            planRepository.deleteById(id);
            return ResponseEntity.noContent().build();// 204
        }
        return ResponseEntity.notFound().build();
    }
}