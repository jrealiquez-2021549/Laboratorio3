package com.juliorealiquez.mechanicalWorkshop.service;

import com.juliorealiquez.mechanicalWorkshop.model.Repuesto;
import com.juliorealiquez.mechanicalWorkshop.repository.RepuestoRepository;
import com.juliorealiquez.mechanicalWorkshop.repository.VentaDetalleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepuestoServiceImpl implements RepuestoService {

    private final RepuestoRepository repuestoRepository;
    private final VentaDetalleRepository ventaDetalleRepository;

    public RepuestoServiceImpl(RepuestoRepository repuestoRepository, VentaDetalleRepository ventaDetalleRepository) {
        this.repuestoRepository = repuestoRepository;
        this.ventaDetalleRepository = ventaDetalleRepository;
    }

    @Override
    public List<Repuesto> getAllRepuestos() {
        return repuestoRepository.findAll();
    }

    @Override
    public Repuesto getRepuestoById(Integer id) {
        return repuestoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Repuesto no encontrado con id: " + id));
    }

    @Override
    public Repuesto saveRepuesto(Repuesto repuesto) {
        repuestoRepository.findByNombreRepuesto(repuesto.getNombreRepuesto())
                .ifPresent(r -> { throw new DuplicateFieldException("Ya existe un repuesto con ese nombre"); });

        return repuestoRepository.save(repuesto);
    }

    @Override
    public Repuesto updateRepuesto(Integer id, Repuesto repuesto) {
        Repuesto existing = getRepuestoById(id);

        repuestoRepository.findByNombreRepuesto(repuesto.getNombreRepuesto())
                .filter(r -> !r.getIdRepuesto().equals(id))
                .ifPresent(r -> { throw new DuplicateFieldException("Ya existe un repuesto con ese nombre"); });

        existing.setNombreRepuesto(repuesto.getNombreRepuesto());
        existing.setPrecio(repuesto.getPrecio());
        existing.setStock(repuesto.getStock());

        return repuestoRepository.save(existing);
    }

    @Override
    public void deleteRepuesto(Integer id) {
        Repuesto repuesto = getRepuestoById(id);

        if (ventaDetalleRepository.existsByRepuesto(repuesto)) {
            throw new DeleteRestrictionException("No se puede eliminar el repuesto porque está en detalles de venta");
        }

        repuestoRepository.delete(repuesto);
    }
}