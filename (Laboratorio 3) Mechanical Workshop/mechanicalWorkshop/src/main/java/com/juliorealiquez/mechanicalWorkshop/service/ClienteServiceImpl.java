package com.juliorealiquez.mechanicalWorkshop.service;

import com.juliorealiquez.mechanicalWorkshop.model.Cliente;
import com.juliorealiquez.mechanicalWorkshop.repository.ClienteRepository;
import com.juliorealiquez.mechanicalWorkshop.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final VentaRepository ventaRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository, VentaRepository ventaRepository) {
        this.clienteRepository = clienteRepository;
        this.ventaRepository = ventaRepository;
    }

    @Override
    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente getClienteById(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con id: " + id));
    }

    @Override
    public Cliente saveCliente(Cliente cliente) {
        clienteRepository.findByNombreClienteAndApellidoClienteAndTelefono(
                cliente.getNombreCliente(), cliente.getApellidoCliente(), cliente.getTelefono()
        ).ifPresent(c -> { throw new DuplicateFieldException("Ya existe un cliente con los mismos datos"); });

        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente updateCliente(Integer id, Cliente cliente) {
        Cliente existing = getClienteById(id);

        clienteRepository.findByNombreClienteAndApellidoClienteAndTelefono(
                        cliente.getNombreCliente(), cliente.getApellidoCliente(), cliente.getTelefono()
                ).filter(c -> !c.getIdCliente().equals(id))
                .ifPresent(c -> { throw new DuplicateFieldException("Ya existe un cliente con los mismos datos"); });

        existing.setNombreCliente(cliente.getNombreCliente());
        existing.setApellidoCliente(cliente.getApellidoCliente());
        existing.setTelefono(cliente.getTelefono());
        existing.setDireccion(cliente.getDireccion());

        return clienteRepository.save(existing);
    }

    @Override
    public void deleteCliente(Integer id) {
        Cliente cliente = getClienteById(id);

        if (ventaRepository.existsByCliente(cliente)) {
            throw new DeleteRestrictionException("No se puede eliminar el cliente porque tiene ventas registradas");
        }

        clienteRepository.delete(cliente);
    }
}