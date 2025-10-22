package com.example.salonmanagement.service;

import com.example.salonmanagement.dto.CustomerDTO;
import com.example.salonmanagement.entity.CustomerEntity;
import com.example.salonmanagement.exception.ResourceNotFoundException;
import com.example.salonmanagement.repository.CustomerRepository;
import com.example.salonmanagement.util.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repo;

    public List<CustomerDTO> getAllCustomers() {
        return repo.findAll().stream()
                .map(CustomerMapper::toDTO)
                .toList();
    }

    public CustomerDTO getCustomerById(Long id) {
        CustomerEntity e = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng ID: " + id));
        return CustomerMapper.toDTO(e);
    }

    public CustomerDTO createCustomer(CustomerDTO dto) {
        CustomerEntity entity = CustomerMapper.toEntity(dto);
        return CustomerMapper.toDTO(repo.save(entity));
    }

    public CustomerDTO updateCustomer(Long id, CustomerDTO dto) {
        CustomerEntity existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng ID: " + id));

        existing.setName(dto.getName());
        existing.setPhone(dto.getPhone());
        existing.setEmail(dto.getEmail());
        existing.setMemberType(dto.getMemberType());
        existing.setLoyaltyPoints(dto.getLoyaltyPoints());

        return CustomerMapper.toDTO(repo.save(existing));
    }

    public void deleteCustomer(Long id) {
        if (!repo.existsById(id))
            throw new ResourceNotFoundException("Không tìm thấy khách hàng ID: " + id);
        repo.deleteById(id);
    }
}
