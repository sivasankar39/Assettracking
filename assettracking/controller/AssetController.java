package com.example.assettracking.controller;

import com.example.assettracking.entity.Asset;
import com.example.assettracking.service.AssetService;

import io.micrometer.common.util.StringUtils;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/assets")
public class AssetController {

    private final AssetService service;

    public AssetController(AssetService service) {
        this.service = service;
    }

    @PostMapping
    public Asset create(@RequestBody Asset asset) {
        return service.create(asset);
    }

    @GetMapping
    public List<Asset> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Asset getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PatchMapping("/{id}")
    public Asset updateAssetById(@PathVariable Long id, @RequestBody Asset asset) {
    	
    	Asset existingAsset = service.getById(id);
    	
    	if(Objects.nonNull(existingAsset)) {
    		
    		if(StringUtils.isNotBlank(asset.getName())) {
    			
    			existingAsset.setName(asset.getName());
    		}
    		
    		if(StringUtils.isNotBlank(asset.getType())) {
    			
    			existingAsset.setType(asset.getType());
    		}
    		
            if(asset.getPrice() != null) {
    			
    			existingAsset.setPrice(asset.getPrice());
    		}
    		
    		return service.create(existingAsset);   
    		
    	} else {
    		
    		throw new RuntimeException("Asset not found");
    		
    	}
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted successfully";
    }
}