package com.app.factories;

import com.app.enums.ERole;
import com.app.exceptions.RoleNotFoundException;
import com.app.modals.Role;
import com.app.services.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RoleFactory {
    @Autowired
    RoleService roleService;

    public Role getInstance(String role) throws RoleNotFoundException {


        switch (role) {
            case "admin":
                return roleService.findByName(ERole.ROLE_ADMIN);
            case "user":
                return roleService.findByName(ERole.ROLE_ADMIN);
            default:
                throw new RoleNotFoundException("Invalid role name: " + role);
        }


    }

}
