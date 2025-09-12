package com.juliorealiquez.mechanicalWorkshop.service;

import com.juliorealiquez.mechanicalWorkshop.model.Venta;
import com.juliorealiquez.mechanicalWorkshop.repository.VentaRepository;
import com.juliorealiquez.mechanicalWorkshop.repository.VentaDetalleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final VentaDetalleRepository ventaDetalleRepository;

    public VentaServiceImpl(VentaRepository ventaRepository, VentaDetalleRepository ventaDetalleRepository) {
        this.ventaRepository = ventaRepository;
        this.ventaDetalleRepository = ventaDetalleRepository;
    }

    @Override
    public List<Venta> getAllVentas() {
        return ventaRepository.findAll();
    }

    @Override
    public Venta getVentaById(Integer id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Venta no encontrada con id: " + id));
    }

    @Override
    public Venta saveVenta(Venta venta) {
        // Verificar duplicado
        ventaRepository.findByFechaVentaAndCliente(venta.getFechaVenta(), venta.getCliente())
                .ifPresent(v -> {
                    throw new DuplicateFieldException("Ya existe una venta con esta fecha para el cliente seleccionado");
                });

        return ventaRepository.save(venta);
    }

    @Override
    public Venta updateVenta(Integer id, Venta venta) {
        Venta existing = ventaRepository.findById(id)
                .orElseThrow(() -> new DuplicateFieldException("La venta con ID " + id + " no existe"));

        ventaRepository.findByFechaVentaAndCliente(venta.getFechaVenta(), venta.getCliente())
                .filter(v -> !v.getIdVenta().equals(id))
                .ifPresent(v -> {
                    throw new DuplicateFieldException("Ya existe una venta con esta fecha para el cliente seleccionado");
                });

        existing.setFechaVenta(venta.getFechaVenta());
        existing.setTotalVenta(venta.getTotalVenta());
        existing.setCliente(venta.getCliente());

        return ventaRepository.save(existing);
    }

    @Override
    public void deleteVenta(Integer id) {
        Venta venta = getVentaById(id);

        if (ventaDetalleRepository.existsByVenta(venta)) {
            throw new DeleteRestrictionException("No se puede eliminar la venta porque tiene detalles asociados");
        }

        ventaRepository.delete(venta);
    }
}