package com.ausyexpo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ausyexpo.model.Material;
import com.ausyexpo.repository.MaterialRepository;

@Service
@Transactional
public class MaterialService {

    @Autowired
    private MaterialRepository materialRepository;

    // Get all materials sorted by materialName
    public List<Material> getAllMaterials() {
        return materialRepository.findAll(Sort.by(Sort.Direction.ASC, "materialName"));
    }

    // Get material by ID
    public Optional<Material> getMaterialById(Long id) {
        return materialRepository.findById(id);
    }

    // Create a new material
    public Material createMaterial(Material material) {
        // Check if material with same name exists
        if (materialRepository.existsByMaterialName(material.getMaterialName())) {
            throw new RuntimeException("Material with name '" + material.getMaterialName() + "' already exists");
        }

        // Set default active status
        if (material.getIsActive() == null) {
            material.setIsActive(true);
        }

        return materialRepository.save(material);
    }

    // Update existing material
    public Material updateMaterial(Long id, Material materialDetails) {
        Optional<Material> optionalMaterial = materialRepository.findById(id);
        if (!optionalMaterial.isPresent()) {
            throw new RuntimeException("Material not found with id: " + id);
        }

        Material material = optionalMaterial.get();

        // Check if another material with same name exists (excluding current)
        if (!material.getMaterialName().equals(materialDetails.getMaterialName()) &&
                materialRepository.existsByMaterialName(materialDetails.getMaterialName())) {
            throw new RuntimeException("Material with name '" + materialDetails.getMaterialName() + "' already exists");
        }

        // Update fields
        material.setMaterialName(materialDetails.getMaterialName());
        material.setDescription(materialDetails.getDescription());
        material.setIsActive(materialDetails.getIsActive());

        return materialRepository.save(material);
    }

    // Delete material
    public void deleteMaterial(Long id) {
        Optional<Material> optionalMaterial = materialRepository.findById(id);
        if (!optionalMaterial.isPresent()) {
            throw new RuntimeException("Material not found with id: " + id);
        }
        materialRepository.deleteById(id);
    }

    // Search materials with optional isActive filter
    public List<Material> searchMaterials(String searchTerm, Boolean isActive) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            if (isActive != null) {
                return materialRepository.findByIsActive(isActive);
            }
            return materialRepository.findAll(Sort.by(Sort.Direction.ASC, "materialName"));
        }

        searchTerm = searchTerm.trim();

        if (isActive != null) {
            return materialRepository.findByIsActiveAndSearchTerm(isActive, searchTerm);
        }

        return materialRepository.findBySearchTerm(searchTerm);
    }

    // Get only active materials
    public List<Material> getActiveMaterials() {
        return materialRepository.findByIsActive(true);
    }

    // Get only inactive materials
    public List<Material> getInactiveMaterials() {
        return materialRepository.findByIsActive(false);
    }

    // Toggle active/inactive status
    public Material toggleMaterialStatus(Long id) {
        Optional<Material> optionalMaterial = materialRepository.findById(id);
        if (!optionalMaterial.isPresent()) {
            throw new RuntimeException("Material not found with id: " + id);
        }

        Material material = optionalMaterial.get();
        material.setIsActive(!material.getIsActive());
        return materialRepository.save(material);
    }
}
