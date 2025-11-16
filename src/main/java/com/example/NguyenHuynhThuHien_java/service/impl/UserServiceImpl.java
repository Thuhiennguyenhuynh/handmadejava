package com.example.NguyenHuynhThuHien_java.service.impl;

import com.example.NguyenHuynhThuHien_java.dto.LoginRequest;
import com.example.NguyenHuynhThuHien_java.dto.RegisterRequest;
import com.example.NguyenHuynhThuHien_java.dto.UserDTO;
import com.example.NguyenHuynhThuHien_java.entity.User;
import com.example.NguyenHuynhThuHien_java.repository.UserRepository;
import com.example.NguyenHuynhThuHien_java.service.UserService;
import com.example.NguyenHuynhThuHien_java.security.JwtTokenUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenUtil jwtTokenUtil;
    private final AuthenticationManager authManager;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,
                           JwtTokenUtil jwtTokenUtil, AuthenticationManager authManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenUtil = jwtTokenUtil;
        this.authManager = authManager;
    }

    @Override
    public String register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .email(request.getEmail())
                .address(request.getAddress())
                .phoneNumber(request.getPhoneNumber())
                .role("USER")
                .build();

        userRepository.save(user);
        return jwtTokenUtil.generateToken(user.getUsername(), user.getRole());
    }

    @Override
    public String login(LoginRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        return jwtTokenUtil.generateToken(user.getUsername(), user.getRole());
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserDTO(
                        user.getId(),
                        user.getUsername(),
                        user.getName(),
                        user.getRole().toUpperCase(),
                        user.getEmail(),
                        user.getPhoneNumber(),
                        user.getAddress(),
                        null
                )).toList();
    }

    @Override
    public void deleteUser(Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = auth != null ? auth.getName() : null;
        userRepository.findById(id).ifPresentOrElse(user -> {
            if (currentUsername != null && currentUsername.equals(user.getUsername())) {
                throw new RuntimeException("Cannot delete the currently authenticated user");
            }
            userRepository.deleteById(id);
        }, () -> {
            throw new RuntimeException("User not found");
        });
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (dto.getUsername() != null && !dto.getUsername().equals(user.getUsername())) {
            if (userRepository.existsByUsername(dto.getUsername())) {
                throw new RuntimeException("Username already exists");
            }
            user.setUsername(dto.getUsername());
        }
        if (dto.getName() != null) {
            user.setName(dto.getName());
        }

        if (dto.getRole() != null) {
            String roleUpper = dto.getRole().toUpperCase();
            if (!roleUpper.equals("USER") && !roleUpper.equals("ADMIN")) {
                throw new RuntimeException("Invalid role: must be USER or ADMIN");
            }
            user.setRole(roleUpper);
        }

        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhone());
        user.setAddress(dto.getAddress());

        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        userRepository.save(user);

        return new UserDTO(
                user.getId(),
                user.getUsername(),
                user.getName(),
                user.getRole(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getAddress(),
                null
        );
    }

    @Override
public UserDTO getByUsername(String username) {
    User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));

    return new UserDTO(
            user.getId(),
            user.getUsername(),
            user.getName(),
            user.getRole(),
            user.getEmail(),
            user.getPhoneNumber(),
            user.getAddress(),
            null
    );
}

}



// package com.example.NguyenHuynhThuHien_java.service.impl;

// import com.example.NguyenHuynhThuHien_java.dto.LoginRequest;
// import com.example.NguyenHuynhThuHien_java.dto.RegisterRequest;
// import com.example.NguyenHuynhThuHien_java.dto.UserDTO;
// import com.example.NguyenHuynhThuHien_java.entity.User;
// import com.example.NguyenHuynhThuHien_java.repository.UserRepository;
// import com.example.NguyenHuynhThuHien_java.service.UserService;
// import com.example.NguyenHuynhThuHien_java.security.JwtTokenUtil;
// import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.stereotype.Service;
// import org.springframework.security.core.Authentication;
// import org.springframework.security.core.context.SecurityContextHolder;
// import java.util.List;

// @Service
// public class UserServiceImpl implements UserService {

//     private final UserRepository userRepository;
//     private final PasswordEncoder passwordEncoder;
//     private final JwtTokenUtil jwtTokenUtil;
//     private final AuthenticationManager authManager;

//     public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,
//             JwtTokenUtil jwtTokenUtil, AuthenticationManager authManager) {
//         this.userRepository = userRepository;
//         this.passwordEncoder = passwordEncoder;
//         this.jwtTokenUtil = jwtTokenUtil;
//         this.authManager = authManager;
//     }

//     @Override
//     public String register(RegisterRequest request) {
//         if (userRepository.existsByUsername(request.getUsername())) {
//             throw new RuntimeException("Username already exists");
//         }

//         User user = User.builder()
//                 .username(request.getUsername())
//                 .password(passwordEncoder.encode(request.getPassword()))
//                 .name(request.getName())
//                 .email(request.getEmail())
//                 .address(request.getAddress())
//                 .phoneNumber(request.getPhoneNumber())
//                 .role("USER") // mặc định là USER
//                 .build();

//         userRepository.save(user);
//         // include role in token so JwtTokenUtil.getRole() can read it if needed
//         return jwtTokenUtil.generateToken(user.getUsername(), user.getRole());
//     }

//     @Override
//     public String login(LoginRequest request) {
//         authManager.authenticate(
//                 new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
//         );
//         // fetch user to get role and generate token containing role claim
//         com.example.NguyenHuynhThuHien_java.entity.User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
//         return jwtTokenUtil.generateToken(user.getUsername(), user.getRole());
//     }

//     @Override
//     public List<UserDTO> getAllUsers() {
//         return userRepository.findAll()
//                 .stream()
//                 .map(user -> new UserDTO(
//                 user.getId(),
//                 user.getUsername(),
//                 user.getRole().toUpperCase(), // role đúng vị trí
//                 user.getEmail(), // email
//                 user.getPhoneNumber(), // phone
//                 user.getAddress()
//         )).toList();
//     }

//     @Override
//     public void deleteUser(Long id) {
//         // Prevent deleting currently authenticated user
//         Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//         String currentUsername = auth != null ? auth.getName() : null;
//         userRepository.findById(id).ifPresentOrElse(user -> {
//             if (currentUsername != null && currentUsername.equals(user.getUsername())) {
//                 throw new RuntimeException("Cannot delete the currently authenticated user");
//             }
//             userRepository.deleteById(id);
//         }, () -> {
//             throw new RuntimeException("User not found");
//         });
//     }

//     @Override
//     public UserDTO updateUser(Long id, UserDTO dto) {
//         User user = userRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("User not found"));
//         // Validate username uniqueness if changed
//         if (dto.getUsername() != null && !dto.getUsername().equals(user.getUsername())) {
//             if (userRepository.existsByUsername(dto.getUsername())) {
//                 throw new RuntimeException("Username already exists");
//             }
//             user.setUsername(dto.getUsername());
//         }

//         // Validate role if provided
//         if (dto.getRole() != null) {
//             String roleUpper = dto.getRole().toUpperCase();
//             if (!roleUpper.equals("USER") && !roleUpper.equals("ADMIN")) {
//                 throw new RuntimeException("Invalid role: must be USER or ADMIN");
//             }
//             user.setRole(roleUpper);
//         }

//         userRepository.save(user);

//         return new UserDTO(user.getId(), user.getUsername(), user.getRole(),
//                 user.getEmail(), user.getPhoneNumber(), user.getAddress());
//     }

// }

// @Service
// public class UserServiceImpl implements UserService {
//     private final UserRepository userRepository;
//     private final PasswordEncoder passwordEncoder;
//     private final JwtService jwtService;
//     private final AuthenticationManager authManager;
//     public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,
//                            JwtService jwtService, AuthenticationManager authManager) {
//         this.userRepository = userRepository;
//         this.passwordEncoder = passwordEncoder;
//         this.jwtService = jwtService;
//         this.authManager = authManager;
//     }
//     @Override
//     public String register(RegisterRequest request) {
//         if (userRepository.existsByUsername(request.getUsername())) {
//             throw new RuntimeException("Username already exists");
//         }
//         User user = User.builder()
//                 .username(request.getUsername())
//                 .password(passwordEncoder.encode(request.getPassword()))
//                 .name(request.getName())
//                 .email(request.getEmail())
//                 .address(request.getAddress())
//                 .phoneNumber(request.getPhoneNumber())
//                 .role("USER") // mặc định là USER
//                 .build();
//         userRepository.save(user);
//         return jwtService.generateToken(user.getUsername());
//     }
//     @Override
//     public String login(LoginRequest request) {
//         authManager.authenticate(
//                 new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
//         );
//         return jwtService.generateToken(request.getUsername());
//     }
// }
