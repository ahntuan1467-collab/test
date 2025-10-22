package com.example.salonmanagement.service;

import com.example.salonmanagement.dto.ServiceDTO;
import com.example.salonmanagement.entity.ServiceEntity;
import com.example.salonmanagement.exception.ResourceNotFoundException;
import com.example.salonmanagement.repository.ServiceRepository;
import com.example.salonmanagement.util.ServiceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceService {

    private final ServiceRepository serviceRepository;
    private final ServiceMapper serviceMapper;

    // ✅ Lấy tất cả dịch vụ
    public List<ServiceDTO> getAllServices() {
        return serviceRepository.findAll()
                .stream()
                .map(serviceMapper::toDTO)
                .collect(Collectors.toList());
    }

    // ✅ Lấy 1 dịch vụ theo ID
    public ServiceDTO getServiceById(Long id) {
        ServiceEntity entity = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy dịch vụ với ID = " + id));
        return serviceMapper.toDTO(entity);
    }

    // ✅ Tạo mới dịch vụ
    public ServiceDTO createService(ServiceDTO dto) {
        ServiceEntity entity = serviceMapper.toEntity(dto);
        ServiceEntity saved = serviceRepository.save(entity);
        return serviceMapper.toDTO(saved);
    }

    // ✅ Cập nhật dịch vụ
    public ServiceDTO updateService(Long id, ServiceDTO dto) {
        ServiceEntity existing = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy dịch vụ với ID = " + id));

        existing.setName(dto.getName());
        existing.setCategory(dto.getCategory());
        existing.setPrice(dto.getPrice());
        existing.setDuration(dto.getDuration());
        existing.setDescription(dto.getDescription());

        ServiceEntity updated = serviceRepository.save(existing);
        return serviceMapper.toDTO(updated);
    }

    // ✅ Xoá dịch vụ
    public void deleteService(Long id) {
        if (!serviceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy dịch vụ để xoá với ID = " + id);
        }
        serviceRepository.deleteById(id);
    }
}
