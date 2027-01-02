package com.rutik.inventory_management.user;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepo repo;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse add(AddUserRequest request){
        ensureUserNotExist(request);

        User user = toUser(request);
        hashPassword(user);
        user = repo.save(user);
        return toUserResponse(user);
    }

    public User getEntityById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No user found"));
    }

    public UserResponse get(Long id) {
        return  toUserResponse(getEntityById(id));
    }

    public Page<UserResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(this::toUserResponse);
    }

    @Transactional
    public UserResponse changeRole(Long id, Role newRole){
        User user = getEntityById(id);
        user.setRole(newRole);
        return toUserResponse(user);
    }

    @Transactional
    public void delete(Long id){
        User user = getEntityById(id);
        repo.delete(user);
    }

    private User toUser(AddUserRequest request){
        return User.builder()
                .name(request.name())
                .email(request.email())
                .password(request.password())
                .role(request.role())
                .build();
    }

    private UserResponse toUserResponse(User user){
        return UserResponse.builder()
                .userId(user.getId())
                .name(user.getName())
                .token("token")
                .build();
    }

    private void ensureUserNotExist(AddUserRequest request){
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
}
