package com.example.companymanagement.repository;

import com.example.companymanagement.entity.UserMapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserMapperRepository extends JpaRepository<UserMapper, Long> {

    List<UserMapper> findByUserId(Long userId);

    boolean existsByUserIdAndModuleIdAndPermissionId(Long userId, Long moduleId, Long permissionId);
}
