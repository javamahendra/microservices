package com.app.services;

import com.app.enums.ERole;
import com.app.modals.Role;
import org.springframework.stereotype.Service;

@Service
public interface RoleService {
    Role findByName(ERole eRole);
}