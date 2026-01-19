package com.phegon.PhegonAirline.services;

import com.phegon.PhegonAirline.dtos.Response;
import com.phegon.PhegonAirline.dtos.RoleDTO;

import java.util.List;

public interface RoleService {
    Response<?> createRole(RoleDTO roleDTO);
    Response<?> updateRole(RoleDTO roleDTO);
    Response<List<RoleDTO>> getAllRoles();
}
