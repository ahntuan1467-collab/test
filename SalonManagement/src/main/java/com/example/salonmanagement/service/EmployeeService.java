package com.example.salonmanagement.service;

import com.example.salonmanagement.dto.EmployeeDTO;
import com.example.salonmanagement.entity.EmployeeEntity;
import com.example.salonmanagement.exception.ResourceNotFoundException;
import com.example.salonmanagement.repository.EmployeeRepository;
import com.example.salonmanagement.util.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repo;

    public List<EmployeeDTO> getAllEmployees() {
        return repo.findAll().stream().map(EmployeeMapper::toDTO).toList();
    }

    public EmployeeDTO getEmployeeById(Long id) {
        EmployeeEntity e = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhân viên ID: " + id));
        return EmployeeMapper.toDTO(e);
    }

    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        EmployeeEntity entity = EmployeeMapper.toEntity(dto);
        return EmployeeMapper.toDTO(repo.save(entity));
    }

    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {
        EmployeeEntity existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhân viên ID: " + id));
        existing.setName(dto.getName());
        existing.setPosition(dto.getPosition());
        existing.setPhone(dto.getPhone());
        existing.setSalary(dto.getSalary());
        return EmployeeMapper.toDTO(repo.save(existing));
    }

    public void deleteEmployee(Long id) {
        if (!repo.existsById(id))
            throw new ResourceNotFoundException("Không tìm thấy nhân viên ID: " + id);
        repo.deleteById(id);
    }
}
