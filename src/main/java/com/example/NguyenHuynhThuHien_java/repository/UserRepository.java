package com.example.NguyenHuynhThuHien_java.repository;
import com.example.NguyenHuynhThuHien_java.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
// import com.example.NguyenHuynhThuHien_java.entity.UserEntity;
import org.springframework.stereotype.Repository;
@Repository


public interface  UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
     boolean existsByUsername(String username);
    
}
