package com.yogi.fullstackbackend.repository;

import com.yogi.fullstackbackend.model.User;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>{
}
