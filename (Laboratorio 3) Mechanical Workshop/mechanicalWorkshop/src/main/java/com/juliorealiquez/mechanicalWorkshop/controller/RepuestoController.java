package com.juliorealiquez.mechanicalWorkshop.controller;

import com.juliorealiquez.mechanicalWorkshop.model.Repuesto;
import com.juliorealiquez.mechanicalWorkshop.service.RepuestoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/repuestos")
public class RepuestoController {

    private final RepuestoService repuestoService;

    public RepuestoController(RepuestoService repuestoService) {
        this.repuestoService = repuestoService;
    }

    @GetMapping
    public List<Repuesto> getAllRepuestos() {
        return repuestoService.getAllRepuestos();
    }

    @GetMapping("/{id}")
    public Repuesto getRepuestoById(@PathVariable Integer id) {
        return repuestoService.getRepuestoById(id);
    }

    @PostMapping
    public Repuesto createRepuesto(@Valid @RequestBody Repuesto repuesto) {
        return repuestoService.saveRepuesto(repuesto);
    }

    @PutMapping("/{id}")
    public Repuesto updateRepuesto(@PathVariable Integer id, @Valid @RequestBody Repuesto repuesto) {
        return repuestoService.updateRepuesto(id, repuesto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRepuesto(@PathVariable Integer id) {
        repuestoService.deleteRepuesto(id);
        return ResponseEntity.ok("Repuesto eliminado con éxito");
    }
}