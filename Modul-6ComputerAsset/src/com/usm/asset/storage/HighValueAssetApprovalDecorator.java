package com.usm.asset.storage;

import com.usm.asset.model.ComputerAsset;
import java.math.BigDecimal;

public class HighValueAssetApprovalDecorator implements AssetStorageService {
    private static final BigDecimal BATAS_HARGA_APPROVAL = new BigDecimal("20000000");
    private final AssetStorageService wrappedStorage;

    public HighValueAssetApprovalDecorator(AssetStorageService wrappedStorage) {
        this.wrappedStorage = wrappedStorage;
    }

    @Override
    public void storeAsset(ComputerAsset asset) {
        if (asset != null && asset.purchasePrice() != null
                && asset.purchasePrice().compareTo(BATAS_HARGA_APPROVAL) > 0) {
            System.out.println("[APPROVAL REQUIRED] Membutuhkan persetujuan Kepala Lab IT");
        }
        wrappedStorage.storeAsset(asset);
    }
}