package com.ausyexpo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ausyexpo.model.Material;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {

    // Find materials by name (partial match)
    List<Material> findByMaterialNameContainingIgnoreCase(String materialName);

    // Check if a material with the same name exists
    boolean existsByMaterialName(String materialName);

    // Find materials by active status
    List<Material> findByIsActive(Boolean isActive);

    // Search materials by multiple fields
    @Query("SELECT m FROM Material m WHERE " +
            "LOWER(m.materialName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(m.description) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Material> findBySearchTerm(@Param("searchTerm") String searchTerm);

    // Search active/inactive materials by search term
    @Query("SELECT m FROM Material m WHERE m.isActive = :isActive AND (" +
            "LOWER(m.materialName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(m.description) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) ")
    List<Material> findByIsActiveAndSearchTerm(@Param("isActive") Boolean isActive,
            @Param("searchTerm") String searchTerm);
}
