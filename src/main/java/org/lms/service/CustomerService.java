package org.lms.service;

import org.lms.dto.request.CustomerCreateRequest;
import org.lms.dto.request.CustomerUpdateRequest;
import org.lms.dto.response.CustomerDto;
import org.lms.entity.Customer;
import org.lms.entity.User;
import org.lms.exception.BadRequestException;
import org.lms.exception.ResourceNotFoundException;
import org.lms.repository.CustomerRepository;
import org.lms.repository.UserRepository;
import org.lms.util.PasswordUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerService {
    
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final PasswordUtil passwordUtil;
    
    public CustomerService(CustomerRepository customerRepository,
                           UserRepository userRepository,
                           PasswordUtil passwordUtil) {
        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
        this.passwordUtil = passwordUtil;
    }
    
    public Page<CustomerDto> getAllCustomers(String search, Pageable pageable) {
        Page<Customer> customers;
        if (search != null && !search.trim().isEmpty()) {
            customers = customerRepository.findAllActiveWithSearch(search.trim(), pageable);
        } else {
            customers = customerRepository.findAllActive(pageable);
        }
        
        return customers.map(this::toDto);
    }
    
    public CustomerDto getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .filter(c -> !c.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", id));
        return toDto(customer);
    }
    
    @Transactional
    public CustomerDto createCustomer(CustomerCreateRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }
        
        User user = User.builder()
                .email(request.email())
                .passwordHash(passwordUtil.encode("defaultPassword123")) // Admin should set password
                .role(User.Role.CUSTOMER)
                .build();
        user = userRepository.save(user);
        
        Customer customer = Customer.builder()
                .user(user)
                .name(request.name())
                .phone(request.phone())
                .build();
        customer = customerRepository.save(customer);
        
        return toDto(customer);
    }

    @Transactional
    public CustomerDto updateCustomer(Long id, CustomerUpdateRequest request) {
        Customer customer = customerRepository.findById(id)
                .filter(c -> !c.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", id));
        
        if (request.name() != null && !request.name().trim().isEmpty()) {
            customer.setName(request.name().trim());
        }
        if (request.phone() != null && !request.phone().trim().isEmpty()) {
            customer.setPhone(request.phone().trim());
        }
        
        customer = customerRepository.save(customer);
        return toDto(customer);
    }
    
    @Transactional
    public void deleteCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .filter(c -> !c.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", id));
        
        customer.setDeletedAt(LocalDateTime.now());
        customerRepository.save(customer);
    }
    
    private CustomerDto toDto(Customer customer) {
        return new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getUser().getEmail(),
                customer.getPhone(),
                customer.getCreatedAt(),
                customer.getUpdatedAt()
        );
    }
}
