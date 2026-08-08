package com.aisearchdoc.backend.repository;



import com.aisearchdoc.backend.entity.user;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<user, Long> {

}
