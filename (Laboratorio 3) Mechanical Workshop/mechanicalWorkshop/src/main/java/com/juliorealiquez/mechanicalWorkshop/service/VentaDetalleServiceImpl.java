package com.juliorealiquez.mechanicalWorkshop.service;

import com.juliorealiquez.mechanicalWorkshop.model.VentaDetalle;
import com.juliorealiquez.mechanicalWorkshop.repository.VentaDetalleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaDetalleServiceImpl implements VentaDetalleService {

    private final VentaDetalleRepository ventaDetalleRepository;

    public VentaDetalleServiceImpl(VentaDetalleRepository ventaDetalleRepository) {
        this.ventaDetalleRepository = ventaDetalleRepository;
    }

    @Override
    public List<VentaDetalle> getAllDetalles() {
        return ventaDetalleRepository.findAll();
    }

    @Override
    public VentaDetalle getDetalleById(Integer id) {
        return ventaDetalleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Detalle no encontrado con id: " + id));
    }

    @Override
    public VentaDetalle saveDetalle(VentaDetalle detalle) {
        if (ventaDetalleRepository.existsByVentaAndRepuesto(detalle.getVenta(), detalle.getRepuesto())) {
            throw new DuplicateFieldException("Ya existe un detalle con ese repuesto en la venta");
        }
        return ventaDetalleRepository.save(detalle);
    }

    @Override
    public VentaDetalle updateDetalle(Integer id, VentaDetalle detalle) {
        VentaDetalle existing = getDetalleById(id);

        if (ventaDetalleRepository.existsByVentaAndRepuesto(detalle.getVenta(), detalle.getRepuesto())
                && (!detalle.getVenta().getIdVenta().equals(existing.getVenta().getIdVenta())
                || !detalle.getRepuesto().getIdRepuesto().equals(existing.getRepuesto().getIdRepuesto()))) {
            throw new DuplicateFieldException("Ya existe un detalle con ese repuesto en la venta");
        }

        existing.setCantidad(detalle.getCantidad());
        existing.setPrecioUnitario(detalle.getPrecioUnitario());
        existing.setVenta(detalle.getVenta());
        existing.setRepuesto(detalle.getRepuesto());

        return ventaDetalleRepository.save(existing);
    }

    @Override
    public void deleteDetalle(Integer id) {
        VentaDetalle detalle = getDetalleById(id);
        ventaDetalleRepository.delete(detalle);
    }
}