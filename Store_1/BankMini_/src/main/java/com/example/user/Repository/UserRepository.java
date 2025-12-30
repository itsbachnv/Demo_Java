package com.example.user.Repository;
import com.example.user.Entity.User;
import com.example.user.Entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository
        extends JpaRepository<User, Long>,
        JpaSpecificationExecutor<User> {
    //JPQL – dùng cho nghiệp vụ
    @Query("""
        SELECT u
        FROM User u
        WHERE (u.username = :login OR u.email = :login)
          AND u.status = :status
    """)
    Optional<User> findByLoginAndStatus(
            String login,
            UserStatus status
    );

    //Method name – simple case
    Optional<User> findByUsername(String username);

}
