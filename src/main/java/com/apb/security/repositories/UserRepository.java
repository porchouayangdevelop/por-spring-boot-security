/**
 *
 */
package com.apb.security.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.apb.security.models.Users;

/**
 *
 */
@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

  Optional<Users> findByUsername(String username);

  Boolean existsByUsername(String username);

  Boolean existsByEmail(String email);

  @Query(value = "select u.id ,u.email ,u.username,u.password  from  users u;", nativeQuery = true)
  List<Users> findAll();
}
