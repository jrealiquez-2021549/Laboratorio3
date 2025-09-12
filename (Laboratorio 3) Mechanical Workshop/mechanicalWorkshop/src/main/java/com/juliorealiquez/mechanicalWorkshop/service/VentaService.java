package com.juliorealiquez.mechanicalWorkshop.service;

import com.juliorealiquez.mechanicalWorkshop.model.Venta;
import java.util.List;

public interface VentaService {
    List<Venta> getAllVentas();
    Venta getVentaById(Integer id);
    Venta saveVenta(Venta venta);
    Venta updateVenta(Integer id, Venta venta);
    void deleteVenta(Integer id);
}