
package com.juliorealiquez.mechanicalWorkshop.repository;
import com.juliorealiquez.mechanicalWorkshop.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Optional<Cliente> findByNombreClienteAndApellidoClienteAndTelefono(String nombreCliente, String apellidoCliente, String telefono);
}