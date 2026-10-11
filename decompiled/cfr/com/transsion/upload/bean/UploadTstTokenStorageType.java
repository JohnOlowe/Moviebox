/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.bean;

public final class UploadTstTokenStorageType
extends Enum {
    private static final /* synthetic */ UploadTstTokenStorageType[] $VALUES;
    public static final /* enum */ UploadTstTokenStorageType TST_TOKEN_STORAGE_OSS;
    public static final /* enum */ UploadTstTokenStorageType TST_TOKEN_STORAGE_S3;
    private final String type;

    private static final /* synthetic */ UploadTstTokenStorageType[] $values() {
        UploadTstTokenStorageType uploadTstTokenStorageType = TST_TOKEN_STORAGE_OSS;
        uploadTstTokenStorageType = TST_TOKEN_STORAGE_S3;
        UploadTstTokenStorageType[] uploadTstTokenStorageTypeArray = new UploadTstTokenStorageType[]{uploadTstTokenStorageType, uploadTstTokenStorageType};
        return uploadTstTokenStorageTypeArray;
    }

    static {
        UploadTstTokenStorageType uploadTstTokenStorageType;
        TST_TOKEN_STORAGE_OSS = uploadTstTokenStorageType = new UploadTstTokenStorageType("TST_TOKEN_STORAGE_OSS", 0, "OSS");
        TST_TOKEN_STORAGE_S3 = uploadTstTokenStorageType = new UploadTstTokenStorageType("TST_TOKEN_STORAGE_S3", 1, "S3");
        $VALUES = UploadTstTokenStorageType.$values();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UploadTstTokenStorageType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.type = var3_2;
    }

    public static UploadTstTokenStorageType valueOf(String string2) {
        return Enum.valueOf(UploadTstTokenStorageType.class, string2);
    }

    public static UploadTstTokenStorageType[] values() {
        return (UploadTstTokenStorageType[])$VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }
}

