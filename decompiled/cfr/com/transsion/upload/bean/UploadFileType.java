/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.bean;

public final class UploadFileType
extends Enum {
    private static final /* synthetic */ UploadFileType[] $VALUES;
    public static final /* enum */ UploadFileType OBJECT_NAME_AUDIO;
    public static final /* enum */ UploadFileType OBJECT_NAME_IMAGE;
    public static final /* enum */ UploadFileType OBJECT_NAME_LOGGER;
    public static final /* enum */ UploadFileType OBJECT_NAME_VIDEO;
    private final String type;

    private static final /* synthetic */ UploadFileType[] $values() {
        UploadFileType uploadFileType = OBJECT_NAME_IMAGE;
        uploadFileType = OBJECT_NAME_VIDEO;
        uploadFileType = OBJECT_NAME_AUDIO;
        uploadFileType = OBJECT_NAME_LOGGER;
        UploadFileType[] uploadFileTypeArray = new UploadFileType[]{uploadFileType, uploadFileType, uploadFileType, uploadFileType};
        return uploadFileTypeArray;
    }

    static {
        UploadFileType uploadFileType;
        OBJECT_NAME_IMAGE = uploadFileType = new UploadFileType("OBJECT_NAME_IMAGE", 0, "image");
        OBJECT_NAME_VIDEO = uploadFileType = new UploadFileType("OBJECT_NAME_VIDEO", 1, "video");
        OBJECT_NAME_AUDIO = uploadFileType = new UploadFileType("OBJECT_NAME_AUDIO", 2, "audio");
        OBJECT_NAME_LOGGER = uploadFileType = new UploadFileType("OBJECT_NAME_LOGGER", 3, "logger");
        $VALUES = UploadFileType.$values();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UploadFileType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.type = var3_2;
    }

    public static UploadFileType valueOf(String string2) {
        return Enum.valueOf(UploadFileType.class, string2);
    }

    public static UploadFileType[] values() {
        return (UploadFileType[])$VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }
}

