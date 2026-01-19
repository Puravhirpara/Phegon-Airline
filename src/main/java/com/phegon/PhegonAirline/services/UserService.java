package com.phegon.PhegonAirline.services;

import com.phegon.PhegonAirline.dtos.Response;
import com.phegon.PhegonAirline.dtos.UserDTO;
import com.phegon.PhegonAirline.entities.User;

import java.util.List;

public interface UserService {

    User currentUser();

    Response<?> updateMyAccount(UserDTO userDTO);

    Response<List<UserDTO>> getAllPilots();

    Response<UserDTO> getAccountDetails();
}
