package org.istad.stockms.service;

import org.istad.stockms.dto.UserRequest;
import org.istad.stockms.dto.UserRespond;
import org.istad.stockms.dto.UserUpdateRequest;
import org.istad.stockms.model.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {
    // Pagination
    Page<UserRespond> getAllWithPagination(int pageNumber , int pageSize);


    List<UserRespond> getAll();
    UserRespond getById(UUID id);
    UserRespond createUser(UserRequest request);
    void deleteUser(UUID id);
    UserRespond updateUser(UUID id , UserUpdateRequest userUpdateRequest);
    UserRespond patchUser(UUID id , User user);
}
