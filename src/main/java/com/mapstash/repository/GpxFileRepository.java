package com.mapstash.repository;

import com.mapstash.model.GpxFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface GpxFileRepository extends JpaRepository<GpxFile, String> {
    Optional<GpxFile> findByChecksum(String checksum);

    @Query("SELECT f FROM GpxFile f " +
           "WHERE (:name IS NULL OR LOWER(f.name) LIKE LOWER(CONCAT('%', :name, '%'))) " +
           "AND (:from IS NULL OR f.uploadDate >= :from) " +
           "AND (:to IS NULL OR f.uploadDate <= :to) " +
           "ORDER BY f.uploadDate DESC")
    List<GpxFile> findByNameAndUploadDateRange(@Param("name") String name, @Param("from") LocalDateTime from, @Param("to") LocalDateTime to);
}
