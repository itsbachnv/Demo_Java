package com.example.demologin.Repository;
import com.example.demologin.Entity.User;
import com.example.demologin.Entity.UserStatus;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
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
