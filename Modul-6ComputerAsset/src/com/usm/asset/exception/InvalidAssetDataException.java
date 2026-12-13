package com.usm.asset.exception;

public class InvalidAssetDataException extends AssetStorageException {
    public InvalidAssetDataException() {
        super("ERR_INVALID_DATA", "Gagal simpan: Serial Number tidak boleh null atau kosong!");
    }

    public InvalidAssetDataException(String message) {
        super("ERR_INVALID_DATA", message);
    }
}