package org.lms.dto.response;

import java.util.List;

public record CustomersListResponse(
    Boolean success,
    List<CustomerDto> customers,
    Pagination pagination
) {
    public record Pagination(
        Integer page,
        Integer limit,
        Integer total
    ) {}
    
    public static CustomersListResponse success(List<CustomerDto> customers, Pagination pagination) {
        return new CustomersListResponse(true, customers, pagination);
    }
}
