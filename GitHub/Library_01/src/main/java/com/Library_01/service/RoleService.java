package com.Library_01.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Library_01.entity.Role;
import com.Library_01.respository.RoleRespository;

@Service
public class RoleService {

    @Autowired
    private RoleRespository rr;

    // Create Role
    public String addRole(Role role) {
        rr.save(role);
        return "Role Added Successfully";
    }

    // Read all roles
    public List<Role> readAllRoles() {
        return rr.findAll();
    }

    // Read single role by id
    public Role readRole(int id) {
        return rr.findById(id).orElse(null);
    }

    // Update Role
    public String updateRole(int id, Role newRole) {
        Role old = rr.findById(id).orElse(null);

        if (old == null) {
            return "Role Not Found!";
        }

        old.setRoleName(newRole.getRoleName());  // updating value
        rr.save(old);

        return "Role Updated Successfully";
    }

    // Delete Role
    public String deleteRole(int id) {
        rr.deleteById(id);
        return "Role Deleted Successfully";
    }

	public String deleteAllRoles() {
		// TODO Auto-generated method stub
		return "Successfully deleted all user";
	}
}