package com.juliorealiquez.mechanicalWorkshop.service;

import com.juliorealiquez.mechanicalWorkshop.model.Repuesto;
import java.util.List;

public interface RepuestoService {
    List<Repuesto> getAllRepuestos();
    Repuesto getRepuestoById(Integer id);
    Repuesto saveRepuesto(Repuesto repuesto);
    Repuesto updateRepuesto(Integer id, Repuesto repuesto);
    void deleteRepuesto(Integer id);
}