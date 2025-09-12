package com.juliorealiquez.mechanicalWorkshop.repository;
import com.juliorealiquez.mechanicalWorkshop.model.Cliente;
import com.juliorealiquez.mechanicalWorkshop.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {
    Optional<Venta> findByFechaVentaAndCliente(LocalDateTime fechaVenta, Cliente cliente);
    boolean existsByCliente(Cliente cliente);
}