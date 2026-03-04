package com.example.assettracking.service;

import com.example.assettracking.entity.Asset;
import com.example.assettracking.repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class AssetServiceImpl implements AssetService {

    private final AssetRepository repository;

    public AssetServiceImpl(AssetRepository repository) {
        this.repository = repository;
    }

    @Override
    public Asset create(Asset asset) {
        asset.setDeleted(false);
        return repository.save(asset);
    }

    @Override
    public List<Asset> getAll() {
        return repository.findByDeletedFalse();
    }

    @Override
    public Asset getById(Long id) {
        Optional<Asset> asset = repository.findById(id);      
        return asset.filter(a -> !a.isDeleted()).orElse(null);
    }

    @Override
    public void delete(Long id) {
    	Optional<Asset> assetOptional = repository.findById(id); 
    	
    	if(Objects.nonNull(assetOptional)) {
    		
    	}
    		Asset asset = assetOptional.get();    		
    		asset.setDeleted(true);
    		repository.save(asset);		
    }
}