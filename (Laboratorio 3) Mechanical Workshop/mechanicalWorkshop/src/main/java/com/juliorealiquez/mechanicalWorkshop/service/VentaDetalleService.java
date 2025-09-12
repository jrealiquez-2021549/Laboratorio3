package com.juliorealiquez.mechanicalWorkshop.service;

import com.juliorealiquez.mechanicalWorkshop.model.VentaDetalle;
import java.util.List;

public interface VentaDetalleService {
    List<VentaDetalle> getAllDetalles();
    VentaDetalle getDetalleById(Integer id);
    VentaDetalle saveDetalle(VentaDetalle detalle);
    VentaDetalle updateDetalle(Integer id, VentaDetalle detalle);
    void deleteDetalle(Integer id);
}