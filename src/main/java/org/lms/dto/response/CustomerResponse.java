package org.lms.dto.response;

public record CustomerResponse(
    Boolean success,
    CustomerDto customer
) {
    public static CustomerResponse success(CustomerDto customer) {
        return new CustomerResponse(true, customer);
    }
}
