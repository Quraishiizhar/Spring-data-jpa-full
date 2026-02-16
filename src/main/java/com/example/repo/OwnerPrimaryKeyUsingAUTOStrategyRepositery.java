package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Owner;

@Repository
public interface OwnerPrimaryKeyUsingAUTOStrategyRepositery extends JpaRepository<Owner, Integer>{

}
