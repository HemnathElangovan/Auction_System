package com.example.auctionsystem.crud1;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByNameStartingWith(String name);
    List<User> findByNameEndingWith(String name);
    List<User> findByNameContains(String name);
    List<User> findByNameIsContaining(String name);
    List<User> findByNameNotContains(String name);
    List<User> findByNameNotContaining(String name);
    List<User> findByNameNotLike(String name);
    List<User> findByNameAndAmount(String name, Long amount);
    List<User> findByNameOrAmount(String name, Long amount);
}
