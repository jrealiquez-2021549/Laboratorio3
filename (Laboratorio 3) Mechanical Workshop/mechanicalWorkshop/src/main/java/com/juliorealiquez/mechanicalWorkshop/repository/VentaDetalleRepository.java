package com.juliorealiquez.mechanicalWorkshop.repository;

import com.juliorealiquez.mechanicalWorkshop.model.Repuesto;
import com.juliorealiquez.mechanicalWorkshop.model.Venta;
import com.juliorealiquez.mechanicalWorkshop.model.VentaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaDetalleRepository extends JpaRepository<VentaDetalle, Integer> {
    boolean existsByVenta(Venta venta);
    boolean existsByRepuesto(Repuesto repuesto);
    boolean existsByVentaAndRepuesto(Venta venta, Repuesto repuesto);
}