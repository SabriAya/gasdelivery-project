package ma.gasdelivery.customer.service;

import lombok.RequiredArgsConstructor;
import ma.gasdelivery.customer.dto.CustomerRequest;
import ma.gasdelivery.customer.dto.CustomerResponse;
import ma.gasdelivery.customer.entity.Customer;
import ma.gasdelivery.customer.exception.CustomerNotFoundException;
import ma.gasdelivery.customer.mapper.CustomerMapper;
import ma.gasdelivery.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Transactional(readOnly = true)
    public List<CustomerResponse> findAll() {
        return customerRepository.findAll().stream()
                .map(customerMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public CustomerResponse findById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Client introuvable avec l'id " + id));
        return customerMapper.toDTO(customer);
    }

    public CustomerResponse create(CustomerRequest request) {
        Customer customer = customerMapper.toEntity(request);
        return customerMapper.toDTO(customerRepository.save(customer));
    }
}