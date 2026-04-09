package com.hospital.repository;

import com.hospital.entity.PasswordChangeRequest;
import com.hospital.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);

    // ====================== Password Change Request Methods ======================

    // Fixed: Use TRUE / FALSE (uppercase) in JPQL/HQL
    @Query("SELECT p FROM PasswordChangeRequest p WHERE p.approved = FALSE ORDER BY p.requestedAt DESC")
    List<PasswordChangeRequest> findPendingPasswordChangeRequests();

    @Query("SELECT p FROM PasswordChangeRequest p WHERE p.id = :id")
    Optional<PasswordChangeRequest> findPasswordChangeRequestById(@Param("id") Long id);

    // Custom save method using native query (safer for cross-entity save)
    @Modifying
    @Query(value = "INSERT INTO password_change_requests (user_id, new_password, requested_by, requested_at, approved) " +
                   "VALUES (:#{#request.user.id}, :#{#request.newPassword}, :#{#request.requestedBy}, :#{#request.requestedAt}, false)",
           nativeQuery = true)
    void savePasswordChangeRequest(@Param("request") PasswordChangeRequest request);
}