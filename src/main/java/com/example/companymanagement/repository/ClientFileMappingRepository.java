package com.example.companymanagement.repository;

import com.example.companymanagement.entity.ClientFileMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface ClientFileMappingRepository extends JpaRepository<ClientFileMapping, Long> {
    void deleteByFileId(Long fileId);


    @Query("SELECT m.fileId FROM ClientFileMapping m WHERE m.clientId = :clientId")
    List<Long> findFileIdsByClientId(@Param("clientId") Long clientId);

    @Query("SELECT m.fileId FROM ClientFileMapping m WHERE m.companyId = :companyId")
    List<Long> findFileIdsByCompanyId(@Param("companyId") Long companyId);

}