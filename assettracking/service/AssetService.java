package com.example.assettracking.service;

import com.example.assettracking.entity.Asset;
import java.util.List;

public interface AssetService {

    Asset create(Asset asset);

    List<Asset> getAll();

    Asset getById(Long id);

    void delete(Long id);
}