package com.Chief.MPaas.repository;

import com.Chief.MPaas.Entities.repoInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repoRepository extends JpaRepository<repoInfo,Long> {
}
