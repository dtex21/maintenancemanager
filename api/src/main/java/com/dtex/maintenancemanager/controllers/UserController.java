package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.UserMapper;
import com.dtex.maintenancemanager.dtos.requests.UserRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.UserResponseDTO;
import com.dtex.maintenancemanager.models.User;
import com.dtex.maintenancemanager.repositories.UserRepository;
import com.dtex.maintenancemanager.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController extends AbstractBaseController<User, UserRepository, UserRequestDTO, UserResponseDTO, UserMapper, UserService> {
}
