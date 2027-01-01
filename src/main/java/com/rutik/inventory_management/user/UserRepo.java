package com.rutik.inventory_management.user;

import org.springframework.data.jpa.repository.JpaRepository;

interface UserRepo extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}
