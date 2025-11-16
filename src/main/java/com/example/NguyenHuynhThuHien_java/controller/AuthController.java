    // package com.example.NguyenHuynhThuHien_java.controller;
    // import com.example.NguyenHuynhThuHien_java.dto.LoginRequest;
    // import com.example.NguyenHuynhThuHien_java.dto.RegisterRequest;
    // import com.example.NguyenHuynhThuHien_java.service.UserService;
    // import org.springframework.web.bind.annotation.*;

    // @RestController
    // @RequestMapping("/api/auth")
    // @CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
    // public class AuthController {

    //     private final UserService userService;

    //     public AuthController(UserService userService) {
    //         this.userService = userService;
    //     }

    //     @PostMapping("/register")
    //     public String register(@RequestBody RegisterRequest request) {
    //         return userService.register(request);
    //     }

    //     @PostMapping("/login")
    //     public String login(@RequestBody LoginRequest request) {
    //         return userService.login(request);
    //     }

    //     @PostMapping("/logout")
    //     public String logout() {
    //         // Client chỉ cần xoá token ở frontend, JWT không có cơ chế invalidation mặc định
    //         return "Logged out successfully";
    //     }
    // }

package com.example.NguyenHuynhThuHien_java.controller;

import com.example.NguyenHuynhThuHien_java.dto.LoginRequest;
import com.example.NguyenHuynhThuHien_java.dto.RegisterRequest;
import com.example.NguyenHuynhThuHien_java.dto.UserDTO;
import com.example.NguyenHuynhThuHien_java.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;



import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")  // yêu cầu token với ROLE_ADMIN
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/logout")
    public String logout() {
        return "Logged out successfully";
    }

    // Xoá user theo id
    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {// Lấy id từ đường dẫn
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }

    // Sửa user (ví dụ đổi role hoặc email)
    @PutMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserDTO updateUser(@PathVariable Long id, @RequestBody UserDTO dto) {
        return userService.updateUser(id, dto);
    }



     @GetMapping("/me")
    public ResponseEntity<UserDTO> getCurrentUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String username = authentication.getName();
        UserDTO user = userService.getByUsername(username);
        return ResponseEntity.ok(user);
    }
}



    // package com.example.NguyenHuynhThuHien_java.controller;

    // import org.springframework.web.bind.annotation.CrossOrigin;
    // import org.springframework.web.bind.annotation.GetMapping;
    // import org.springframework.web.bind.annotation.PostMapping;
    // import org.springframework.web.bind.annotation.RequestMapping;
    // import org.springframework.web.bind.annotation.RequestParam;
    // import org.springframework.web.bind.annotation.RestController;
    // import org.springframework.security.authentication.AuthenticationManager;
    // import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    // import org.springframework.security.core.Authentication;
    // import org.springframework.security.core.context.SecurityContextHolder;
    // import org.springframework.security.access.prepost.PreAuthorize;
    // import org.springframework.security.crypto.password.PasswordEncoder;
    // import com.example.NguyenHuynhThuHien_java.repository.UserRepository;
    // import com.example.NguyenHuynhThuHien_java.entity.UserEntity;
    // import lombok.RequiredArgsConstructor;
    // import java.util.List;
    // import java.util.stream.Collectors;
    // import com.example.NguyenHuynhThuHien_java.dto.UserDTO;

    // @RestController
    // @RequestMapping("/api/auth")
    // @CrossOrigin(origins = "*")
    // @RequiredArgsConstructor

    // public class AuthController {

    //     private final AuthenticationManager authenticationManager;
    //     private final UserRepository userRepository;
    //     private final PasswordEncoder passwordEncoder;

    //     @PostMapping("/login")
    //     public String login(@RequestParam String
        
    //     username, @RequestParam
    //     String password

        
    //         ) {
    //         Authentication authentication = authenticationManager.authenticate(
    //                 new UsernamePasswordAuthenticationToken(username, password));
    //         SecurityContextHolder.getContext().setAuthentication(authentication);
    //         return "Login successful!";
    //     }

    //     @GetMapping("/users")
    //     @PreAuthorize("hasRole('ADMIN')")
    //     public List<UserDTO> getAllUsers() {
    //         List<UserEntity> users = userRepository.findAll();
    //         return users.stream()
    //                 .map(user -> new UserDTO(user.getId(), user.getUsername(), user.getRole()))
    //                 .collect(Collectors.toList());
    //     }

    //     @PostMapping("/register")

    //     public String register(@RequestParam String username, @RequestParam String password, @RequestParam String role
    //     ) {
    //         if (userRepository.findByUsername(username).isPresent()) {
    //             return "Username is already taken!";
    //         }
    //         UserEntity newUser = new UserEntity();
    //         newUser.setUsername(username);
    //         newUser.setPassword(passwordEncoder.encode(password)); // Mã hóa mật khẩu
    //         newUser.setRole(role.toUpperCase()); // Vai trò nên là ADMIN hoặc USER
    //         userRepository.save(newUser);
    //         return "User registered successfully!";
    //     }

    // }
    // package com.example.NguyenHuynhThuHien_java.controller;

    // import com.example.NguyenHuynhThuHien_java.dto.LoginRequest;
    // import com.example.NguyenHuynhThuHien_java.dto.UserDTO;
    // import com.example.NguyenHuynhThuHien_java.entity.UserEntity;
    // import com.example.NguyenHuynhThuHien_java.repository.UserRepository;
    // import com.example.NguyenHuynhThuHien_java.security.JwtTokenUtil;
    // import lombok.RequiredArgsConstructor;
    // import org.springframework.http.ResponseEntity;
    // import org.springframework.security.access.prepost.PreAuthorize;
    // import org.springframework.security.authentication.AuthenticationManager;
    // import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    // import org.springframework.security.core.Authentication;
    // import org.springframework.security.crypto.password.PasswordEncoder;
    // import org.springframework.web.bind.annotation.*;

    // import java.util.HashMap;
    // import java.util.List;
    // import java.util.Map;
    // import java.util.stream.Collectors;

    // @RestController
    // @RequestMapping("/api/auth")
    // @RequiredArgsConstructor
    // public class AuthController {

    //     private final AuthenticationManager authenticationManager;
    //     private final UserRepository userRepository;
    //     private final PasswordEncoder passwordEncoder;
    //     private final JwtTokenUtil jwtTokenUtil;

    //     @PostMapping("/login")
    //     public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    //         Authentication authentication = authenticationManager.authenticate(
    //                 new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
    //         );

    //         UserEntity user = userRepository.findByUsername(request.getUsername()).orElseThrow();
    //         String token = jwtTokenUtil.generateToken(user.getUsername(), user.getRole());

    //         Map<String, Object> response = new HashMap<>();
    //         response.put("token", token);
    //         response.put("username", user.getUsername());
    //         response.put("role", user.getRole());
    //         return ResponseEntity.ok(response);
    //     }

    //     @GetMapping("/users")
    //     @PreAuthorize("hasRole('ADMIN')") // hoặc hasRole("ADMIN") nếu DB có ROLE_ADMIN
    //     public List<UserDTO> getAllUsers() {
    //         return userRepository.findAll().stream()
    //                 .map(user -> new UserDTO(user.getId(), user.getUsername(), user.getRole()))
    //                 .collect(Collectors.toList());
    //     }

    //     @PostMapping("/register")
    //     public String register(@RequestParam String username,
    //                            @RequestParam String password,
    //                            @RequestParam String role) {
    //         if (userRepository.findByUsername(username).isPresent()) {
    //             return "Username is already taken!";
    //         }
    //         UserEntity newUser = new UserEntity();
    //         newUser.setUsername(username);
    //         newUser.setPassword(passwordEncoder.encode(password));
    //         newUser.setRole(role.toUpperCase());
    //         userRepository.save(newUser);
    //         return "User registered successfully!";
    //     }
    // }
