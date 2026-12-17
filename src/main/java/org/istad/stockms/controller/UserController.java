package org.istad.stockms.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.istad.stockms.dto.UserRequest;
import org.istad.stockms.dto.UserRespond;
import org.istad.stockms.dto.UserUpdateRequest;
import org.istad.stockms.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
   private final UserService userService;

   @GetMapping("/paging")
   public Page<UserRespond> getAllByPagination(
           @RequestParam(required = false , defaultValue = "0")  int pageNumber,
           @RequestParam(required = false , defaultValue = "25")  int pageSize
   ){
       return userService.getAllWithPagination(pageNumber , pageSize);
   }
    @GetMapping
    public List<UserRespond> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserRespond getById(@PathVariable UUID id) {
        return userService.getById(id);
    }

    @PostMapping
    public UserRespond createUser(@Valid  @RequestBody UserRequest request) {
        return userService.createUser(request);
    }

    @PutMapping("/{id}")
    public UserRespond updateUser(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest userUpdateRequest) {
        return userService.updateUser(id, userUpdateRequest);
    }

//    @PatchMapping("/{id}")
//    public User patchUser(
//            @PathVariable UUID id,
//            @RequestBody User user) {
//        return userService.patchUser(id, user);
//    }
//
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable UUID id) {
        userService.deleteUser(id);
        return "User deleted successfully!";
    }

}
