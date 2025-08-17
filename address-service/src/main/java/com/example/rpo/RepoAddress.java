package com.example.rpo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.EntityAddress;

public interface RepoAddress extends JpaRepository<EntityAddress, Long> {
}
