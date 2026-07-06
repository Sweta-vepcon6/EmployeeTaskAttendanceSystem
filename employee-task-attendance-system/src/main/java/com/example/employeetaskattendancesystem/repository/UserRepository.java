package com.example.employeetaskattendancesystem.repository;

        import com.example.employeetaskattendancesystem.entity.User;
        import org.springframework.data.jpa.repository.JpaRepository;
        import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

}