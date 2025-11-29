package com.example.rbac.service;

import com.example.rbac.model.Permission;
import com.example.rbac.model.Role;
import com.example.rbac.model.User;
import com.example.rbac.repo.PermissionRepository;
import com.example.rbac.repo.RoleRepository;
import com.example.rbac.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(PermissionRepository perms, RoleRepository roles, UserRepository users, PasswordEncoder encoder) {
        return args -> {
            // Ensure base permissions for matricula
            List<String> actions = List.of("CREATE","READ","UPDATE","DELETE");
            for (String a : actions) {
                String code = "matricula:" + a;
                perms.findByCode(code).orElseGet(() -> {
                    Permission p = new Permission();
                    p.setResource("matricula");
                    p.setAction(a);
                    p.setCode(code);
                    return perms.save(p);
                });
            }

            // Create Admin role (assign permissions only if none exist to avoid overwriting manual changes)
            Role admin = roles.findByName("Admin").orElseGet(() -> {
                Role r = new Role();
                r.setName("Admin");
                return roles.save(r);
            });
            if (admin.getPermissions() == null || admin.getPermissions().isEmpty()) {
                admin.setPermissions(new java.util.HashSet<>(perms.findAll()));
                roles.save(admin);
            }

            // Create Operador role (assign READ only if not already customized)
            Role operador = roles.findByName("Operador").orElseGet(() -> {
                Role r = new Role();
                r.setName("Operador");
                return roles.save(r);
            });
            if (operador.getPermissions() == null || operador.getPermissions().isEmpty()) {
                Permission read = perms.findByCode("matricula:READ").orElseThrow();
                operador.setPermissions(new java.util.HashSet<>(List.of(read)));
                roles.save(operador);
            }

            // Create default admin user if missing; do not modify existing user's roles
            users.findByUsername("admin").orElseGet(() -> {
                User u = new User();
                u.setUsername("admin");
                u.setPassword(encoder.encode("admin123"));
                u.getRoles().add(admin);
                return users.save(u);
            });
        };
    }
}
