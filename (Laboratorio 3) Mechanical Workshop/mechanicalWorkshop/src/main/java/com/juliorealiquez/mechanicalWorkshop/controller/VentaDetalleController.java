package com.juliorealiquez.mechanicalWorkshop.controller;

import com.juliorealiquez.mechanicalWorkshop.model.VentaDetalle;
import com.juliorealiquez.mechanicalWorkshop.service.VentaDetalleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/venta-detalles")
public class VentaDetalleController {

    private final VentaDetalleService ventaDetalleService;

    public VentaDetalleController(VentaDetalleService ventaDetalleService) {
        this.ventaDetalleService = ventaDetalleService;
    }

    @GetMapping
    public List<VentaDetalle> getAllDetalles() {
        return ventaDetalleService.getAllDetalles();
    }

    @GetMapping("/{id}")
    public VentaDetalle getDetalleById(@PathVariable Integer id) {
        return ventaDetalleService.getDetalleById(id);
    }

    @PostMapping
    public VentaDetalle createDetalle(@Valid @RequestBody VentaDetalle detalle) {
        return ventaDetalleService.saveDetalle(detalle);
    }

    @PutMapping("/{id}")
    public VentaDetalle updateDetalle(@PathVariable Integer id, @Valid @RequestBody VentaDetalle detalle) {
        return ventaDetalleService.updateDetalle(id, detalle);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDetalle(@PathVariable Integer id) {
        ventaDetalleService.deleteDetalle(id);
        return ResponseEntity.ok("Detalle eliminado con éxito");
    }
}