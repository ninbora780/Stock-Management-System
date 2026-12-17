package org.istad.stockms.service.impl;

import lombok.RequiredArgsConstructor;
import org.istad.stockms.dto.UserRequest;
import org.istad.stockms.dto.UserRespond;
import org.istad.stockms.dto.UserUpdateRequest;
import org.istad.stockms.mapper.UserMapper;
import org.istad.stockms.model.User;
import org.istad.stockms.repository.UserRepository;
import org.istad.stockms.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserRespond> getAllWithPagination(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber , pageSize);
        return userRepository.findAll(pageable)
                .map(userMapper::mapperUserToUserResponse);
    }

    @Override
    public List<UserRespond> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper ::mapperUserToUserResponse)
                .toList();
    }

    @Override
    public UserRespond getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapperUserToUserResponse)
                .orElse(null);
    }

    @Override
    public UserRespond createUser(UserRequest request) {

        Optional<User> user =
                userRepository.findByName(request.name());

//        check user
//        if (user.isPresent()) {
//            throw new ResponseStatusException( HttpStatus.CONFLICT,
//                    "Name already exists!");
//        }

        // check just exist or not
//        if (userRepository.existsByName(request.name())){
//            throw new ResponseStatusException( HttpStatus.CONFLICT, "Name already exists!");
//        }

//        jpl
        if (userRepository.checkName(request.name())){
            throw new ResponseStatusException( HttpStatus.CONFLICT, "Name already exists!");
        }

//        if (userRepository.findByEmail(request.email()).isPresent()) {
//            throw new ResponseStatusException(
//                    HttpStatus.CONFLICT,
//                    "Email already exists!"
//            );
//        }

        User newUser = userMapper.mapperUserRequestToUser(request);
        newUser.setIsActive(true);
        User saved = userRepository.save(newUser);
        return userMapper.mapperUserToUserResponse(saved);
    }

    @Override
    public void deleteUser(UUID id) {
        User deleteUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND , "User not found."));
        userRepository.delete(deleteUser);
    }

    @Override
    public UserRespond updateUser(UUID id, UserUpdateRequest userUpdateRequest) {
        User updateUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND , "User not found."));

        updateUser.setName(userUpdateRequest.name());
        updateUser.setIsActive(userUpdateRequest.isActive());
        User savedUser = userRepository.save(updateUser);

        return userMapper.mapperUserToUserResponse(savedUser);
    }

    @Override
    public UserRespond patchUser(UUID id, User user) {
        return null;
    }
}
