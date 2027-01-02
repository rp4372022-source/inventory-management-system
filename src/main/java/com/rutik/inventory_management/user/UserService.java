package com.rutik.inventory_management.user;

import com.rutik.inventory_management.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepo repo;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse add(UserRequest request){
        ensureCanCreateUser(request);
        ensureUserNotExist(request);
        var user = toUser(request);
        hashPassword(user);
        user = repo.save(user);
        return toUserResponse(user);
    }

    public User getEntityById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No user found"));
    }

    public UserResponse get(Long id) {
        User user = getEntityById(id);
        ensureCanGetUser(user);
        return toUserResponse(user);
    }

    public Page<UserResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(this::toUserResponse);
    }

    @Transactional
    public UserResponse changeRole(Long id, Role newRole){
        User user = getEntityById(id);
        ensureCanChangeRole(user, newRole);
        user.setRole(newRole);
        return toUserResponse(user);
    }

    @Transactional
    public void delete(Long id){
        User user = getEntityById(id);
        ensureCanDeleteThisUser(user);
        repo.delete(user);
    }

    private User toUser(UserRequest request){
        return User.builder()
                .name(request.name())
                .email(request.email())
                .password(request.password())
                .role(request.role())
                .build();
    }

    public UserResponse toUserResponse(User user){
        return UserResponse.builder()
                .userId(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }

    private void ensureUserNotExist(UserRequest request){
        if(repo.existsByEmail(request.email())){
            throw new UserAlreadyExistException("User Exists with sane email");
        }
    }

    private void hashPassword(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
    }

    public User getEntityByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow( () -> new UserNotFoundException("No user found with email: "+email));
    }

    private void ensureCanCreateUser(UserRequest request){
        switch (request.role()){
            case ADMIN,SYSTEM_ADMIN -> ensureHasAnyRole(Set.of(Role.OWNER));
            case WAREHOUSE_MANAGER -> ensureHasAnyRole(Set.of(Role.ADMIN ,Role.SYSTEM_ADMIN, Role.OWNER));
            case WORKER -> ensureHasAnyRole(Set.of(Role.ADMIN ,Role.SYSTEM_ADMIN, Role.WAREHOUSE_MANAGER, Role.OWNER));
        }
    }
    private void ensureCanGetUser(User user){
        switch (user.getRole()){
            case ADMIN,SYSTEM_ADMIN -> ensureHasAnyRole(Set.of(Role.OWNER));
            case WAREHOUSE_MANAGER -> ensureHasAnyRole(Set.of(Role.ADMIN ,Role.SYSTEM_ADMIN, Role.OWNER));
            case WORKER -> ensureHasAnyRole(Set.of(Role.ADMIN ,Role.SYSTEM_ADMIN, Role.WAREHOUSE_MANAGER, Role.OWNER));
        }
    }
    private void ensureCanChangeRole(User user, Role newRole){
        switch (newRole){
            case ADMIN,SYSTEM_ADMIN -> ensureHasAnyRole(Set.of(Role.OWNER));
            case WAREHOUSE_MANAGER -> ensureHasAnyRole(Set.of(Role.ADMIN ,Role.SYSTEM_ADMIN, Role.OWNER));
            case WORKER -> ensureHasAnyRole(Set.of(Role.ADMIN ,Role.SYSTEM_ADMIN, Role.OWNER));
        }
    }
    private void ensureCanDeleteThisUser(User user){
        switch (user.getRole()){
            case ADMIN,SYSTEM_ADMIN -> ensureHasAnyRole(Set.of(Role.OWNER));
            case WAREHOUSE_MANAGER -> ensureHasAnyRole(Set.of(Role.ADMIN ,Role.SYSTEM_ADMIN, Role.OWNER));
            case WORKER -> ensureHasAnyRole(Set.of(Role.ADMIN ,Role.SYSTEM_ADMIN, Role.WAREHOUSE_MANAGER, Role.OWNER));
        }
    }
    private void ensureHasAnyRole(Set<Role> allowedRoles){
        Role currentUserRole = ((CustomUserDetails)SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser().getRole();
        if(!allowedRoles.contains(currentUserRole)){
            throw new AccessDeniedException("You dont have permission with this role");
        }
    }
}
