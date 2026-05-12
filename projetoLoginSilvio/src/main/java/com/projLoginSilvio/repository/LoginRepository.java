package com.projLoginSilvio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projLoginSilvio.entity.LoginEntity;

public interface LoginRepository extends JpaRepository<LoginEntity, Long> {
	LoginEntity findByUsername(String username);
}

