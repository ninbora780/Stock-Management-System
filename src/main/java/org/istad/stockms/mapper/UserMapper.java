package org.istad.stockms.mapper;

import org.istad.stockms.dto.UserRequest;
import org.istad.stockms.dto.UserRespond;
import org.istad.stockms.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    // what is source ?
    // what is target ?
    UserRespond mapperUserToUserResponse(User user);

    User mapperUserRequestToUser(UserRequest request);
}
