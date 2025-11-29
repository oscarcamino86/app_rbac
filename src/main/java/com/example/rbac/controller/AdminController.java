package com.example.rbac.controller;

import com.example.rbac.model.Permission;
import com.example.rbac.model.Role;
import com.example.rbac.model.User;
import com.example.rbac.repo.PermissionRepository;
import com.example.rbac.repo.RoleRepository;
import com.example.rbac.repo.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PermissionRepository permRepo;
    private final PasswordEncoder encoder;

    public AdminController(UserRepository userRepo, RoleRepository roleRepo, PermissionRepository permRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.permRepo = permRepo;
        this.encoder = encoder;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("users", userRepo.findAll());
        model.addAttribute("roles", roleRepo.findAll());
        model.addAttribute("perms", permRepo.findAll());
        return "admin/dashboard";
    }

    @PostMapping("/users")
    public String createUser(@RequestParam String username, @RequestParam String password) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        userRepo.save(u);
        return "redirect:/admin";
    }

    @PostMapping("/roles")
    public String createRole(@RequestParam String name) {
        Role r = new Role();
        r.setName(name);
        roleRepo.save(r);
        return "redirect:/admin";
    }

    @PostMapping("/roles/{roleId}/permissions")
    public String setRolePermissions(@PathVariable Long roleId, @RequestParam List<String> codes) {
        Role role = roleRepo.findById(roleId).orElseThrow();
        Set<Permission> perms = new HashSet<>();
        for (String code : codes) {
            permRepo.findByCode(code).ifPresent(perms::add);
        }
        role.setPermissions(perms);
        roleRepo.save(role);
        return "redirect:/admin";
    }

    @PostMapping("/users/{userId}/roles")
    public String assignRoleToUser(@PathVariable Long userId, @RequestParam Long roleId) {
        User user = userRepo.findById(userId).orElseThrow();
        Role role = roleRepo.findById(roleId).orElseThrow();
        user.getRoles().add(role);
        userRepo.save(user);
        return "redirect:/admin";
    }

    @PostMapping("/users/{userId}/delete")
    public String deleteUser(@PathVariable Long userId) {
        User user = userRepo.findById(userId).orElseThrow();
        if ("admin".equalsIgnoreCase(user.getUsername())) {
            return "redirect:/admin"; // protect default admin
        }
        userRepo.delete(user);
        return "redirect:/admin";
    }

    @PostMapping("/roles/{roleId}/delete")
    public String deleteRole(@PathVariable Long roleId) {
        Role role = roleRepo.findById(roleId).orElseThrow();
        if ("Admin".equalsIgnoreCase(role.getName())) {
            return "redirect:/admin"; // protect admin role
        }
        // detach from users to avoid constraint issues
        List<User> users = userRepo.findAll();
        for (User u : users) {
            if (u.getRoles().remove(role)) {
                userRepo.save(u);
            }
        }
        roleRepo.delete(role);
        return "redirect:/admin";
    }
}
